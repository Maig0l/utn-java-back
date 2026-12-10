# WellPlayed: Backend

![Java Edition](edition.png)

> Backend API para la aplicación WellPlayed
>
> [Repositorio índice del proyecto](https://github.com/Maig0l/proyecto-dsw)

API REST en Java 21 con Spring Boot 3, Spring Data JPA (Hibernate) y Spring Security con JWT. Guarda los datos en MariaDB. El front (Angular) está en el repositorio `utn-dsw-front`.

## Entrega: Sistema Final de Java

WellPlayed es un catálogo de videojuegos donde los usuarios publican reseñas con puntaje y arman playlists públicas o privadas.

| Integrante | Legajo | GitHub |
| --- | --- | --- |
| Anmuth, Matías | 50349 | [Matiasanin](https://github.com/Matiasanin) |
| Cabanellas, Miguel | 51537 | [maig0l](https://github.com/maig0l) |
| Casado, Luciano Agustín | 51085 | [luchocsd](https://github.com/luchocsd) |
| Salvia, Ricardo Tomas | 44771 | [rst5150](https://github.com/rst5150) |

- **Sitio publicado:** https://wellplayed.click/ (API en https://back.wellplayed.click/api)
- **Front:** [utn-dsw-front](https://github.com/Maig0l/utn-dsw-front), rama `main-java`
- **Back:** este repositorio, rama `main`

### Alcance

Alcance de Aprobación Directa para un grupo de 4 integrantes. El detalle de dónde se cumple cada punto está en [doc/checklist-del-alcance.md](doc/checklist-del-alcance.md).

- **ABMC simples (5):** tags, estudios, plataformas (con imagen), tiendas y franquicias. Solo ADMIN.
- **ABMC dependientes (2):** juegos (con tags, estudios, plataformas, tiendas y franquicia) y usuarios.
- **CU no ABMC (2):** escribir una reseña (1 por usuario y juego, puntaje de 1 a 5, solo el autor la edita) y crear una playlist (sin juegos repetidos, pública o privada).
- **CU complejos (2):** calificar y descubrir juegos; armar y compartir playlists.
- **Listados complejos (2):** filtro combinado de juegos (tags, plataformas, estudios, franquicias, fechas y promedio de estrellas) y listados con búsqueda en administración.
- **Niveles de acceso (3):** invitado, USER y ADMIN, controlados en el servidor.
- **Extras:** manejo de archivos (imágenes), excepciones propias y log de errores a archivo.

### Documentación y base de datos

| Carpeta | Qué contiene |
| --- | --- |
| [`doc/`](doc/) | Checklist del alcance y diagramas: clases, modelo de datos (DER), arquitectura y flujo de un pedido |
| [`db/`](db/) | `wellplayed_dump.sql` (dump completo: tablas y datos de prueba) y `seed.sql` (solo los datos) |

## Requisitos

- JDK 21
- MariaDB 11 (o MySQL). La forma más simple es correrla en Docker, ver más abajo.
- No hace falta instalar Gradle: el proyecto trae el wrapper (`gradlew`).

## Variables de entorno

Antes de iniciar la aplicación hay que definir estas variables. Si falta alguna de las cuatro primeras, el back no arranca y avisa cuál falta.

| Variable | Obligatoria | Descripción |
| --- | --- | --- |
| `DB_CONN_STRING` | Sí | String de conexión, con host, puerto y nombre del schema. Ejemplo: `jdbc:mariadb://localhost:3307/wellplayed` |
| `DB_USER` | Sí | Usuario de la base con acceso a ese schema |
| `DB_PASS` | Sí | Contraseña de ese usuario |
| `API_SECRET` | Sí | Clave con la que se firman los tokens JWT. Tiene que tener al menos 32 caracteres |
| `CORS_ALLOWED_ORIGINS` | No | Orígenes del front que pueden llamar a la API, separados por coma. Por defecto `http://localhost:4200`. En producción hay que poner el dominio real del front |
| `LOG_FILE` | No | Ruta del archivo de logs. Por defecto `logs/wellplayed.log` |

Estas variables pueden guardarse en Eclipse en: `Run -> Run configurations... -> (pestaña) Environments`

![Env config](envconfig.png)

## Cómo levantarlo

### 1. Base de datos

Con Docker (el puerto 3307 evita chocar con un MySQL instalado en el 3306):

```bash
docker run -d --name wellplayed-db \
  -e MARIADB_ROOT_PASSWORD=rootlocal \
  -e MARIADB_DATABASE=wellplayed -e MARIADB_USER=wellplayed -e MARIADB_PASSWORD=wellplayed \
  -p 3307:3306 mariadb:11
```

Para frenarla: `docker stop wellplayed-db`. Para volver a prenderla: `docker start wellplayed-db`. Los datos se mantienen.

### 2. Back

```bash
export DB_CONN_STRING="jdbc:mariadb://localhost:3307/wellplayed"
export DB_USER=wellplayed
export DB_PASS=wellplayed
export API_SECRET="clave-local-de-desarrollo-de-al-menos-32-caracteres!!"

# Solo la primera vez, para que Hibernate cree las tablas
export SPRING_JPA_GENERATE_DDL=true
export SPRING_JPA_HIBERNATE_DDL_AUTO=update

./gradlew bootRun
```

(En PowerShell: `$env:NOMBRE = "valor"` y `.\gradlew.bat bootRun`.)

`application.properties` trae `ddl-auto=none`: por defecto Hibernate no toca las tablas. Después de la primera vez conviene arrancar sin las dos variables `SPRING_JPA_*`.

Cuando arranca, la API responde en `http://localhost:8080/api/` (el context path es `/api`).

### 3. Primer usuario ADMIN

Todo usuario que se registra queda con rol `USER`. Para tener un ADMIN hay dos caminos:

- **Cargando los datos de prueba** (siguiente sección): ya incluyen un usuario `admin`.
- **A mano:** registrar un usuario (desde el front o con `POST /api/users`) y pasarlo a ADMIN en la base:

  ```bash
  docker exec wellplayed-db mariadb -uwellplayed -pwellplayed wellplayed \
    -e "UPDATE user SET role='ADMIN' WHERE nick='tu_usuario';"
  ```

  La API toma el rol nuevo en el siguiente pedido. En el front hay que cerrar sesión y volver a entrar para ver las opciones de admin.

Una vez que hay un ADMIN, puede dar y quitar el rol a otros usuarios desde la pantalla de usuarios del front (o con `PATCH /api/users/{id}/role`).

### 4. Datos de prueba (opcional)

`db/seed.sql` carga datos de demo: plataformas, tiendas, tags, estudios, franquicias, juegos, usuarios, reseñas y playlists públicas y privadas. Usuarios de prueba: `admin` (ADMIN), `luciano`, `miguel`, `matias` y `ricardo` (USER). Las contraseñas no están en el repo: se guardan solo sus hashes BCrypt, y el grupo las tiene en su documentación.

Se corre una sola vez y a mano, sobre una base recién creada por Hibernate (con las tablas vacías):

```bash
docker exec -i wellplayed-db mariadb -uwellplayed -pwellplayed wellplayed < db/seed.sql
```

No es automático para que no duplique datos al reiniciar el back ni al deployar. Si la base ya tiene datos, el script falla por claves repetidas y no carga nada (corre dentro de una transacción). Para empezar de cero hay que borrar la base y volver a crearla.

**Alternativa: dump completo.** `db/wellplayed_dump.sql` trae las tablas (con sus claves y restricciones) y los mismos datos de prueba, así que no hace falta que Hibernate cree las tablas antes. Ojo: borra y vuelve a crear las tablas que ya existan en esa base.

```bash
docker exec -i wellplayed-db mariadb -uwellplayed -pwellplayed wellplayed < db/wellplayed_dump.sql
```

Las imágenes no están en el dump: se cargan aparte en `uploads/`.

## Tests

```bash
./gradlew test
```

La mayoría son tests unitarios con mocks. `GameFilterIntegrationTest` corre contra una base real, así que antes hay que tener la base prendida, con las tablas creadas, y las variables de entorno obligatorias definidas (ver "Cómo levantarlo"). Los datos que carga ese test se deshacen al terminar.

Cubren las reglas de negocio (una reseña por usuario y juego, privacidad de playlists, gestión de usuarios por ADMIN, puntaje promedio, etc.), el filtro de juegos, el filtro de autenticación y la configuración de CORS.

## Logs

Los logs salen por consola y también a `logs/wellplayed.log` (carpeta ignorada por git). El archivo rota a los 10 MB, guarda 7 días y no pasa de 100 MB en total.

## Estructura

Paquete base `gg.wellplayed.backend`, dentro de `src/main/java`:

| Carpeta | Qué contiene |
| --- | --- |
| `controller` | Endpoints REST: reciben el pedido HTTP y devuelven la respuesta |
| `service` | Reglas de negocio |
| `repository` | Acceso a datos (Spring Data JPA) |
| `model` | Entidades que se mapean a tablas |
| `dataTransfer` | DTOs (objetos que viajan en pedidos y respuestas) |
| `config` | Seguridad, CORS y manejo centralizado de errores |
| `jwt` | Filtro que autentica cada pedido con el token |
| `exception` | Excepciones propias, cada una con su código HTTP |

Las respuestas de la API siguen siempre el formato `{ "message": "...", "data": ... }`.
