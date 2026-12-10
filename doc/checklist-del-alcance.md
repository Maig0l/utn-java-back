# Checklist del alcance

WellPlayed — Sistema Final de Java. Alcance de Aprobación Directa para un grupo de 4 integrantes.

Cada fila indica dónde está cubierto el requerimiento en el código (back en este repo, front en [utn-dsw-front](https://github.com/Maig0l/utn-dsw-front), rama `main-java`).

## Requerimientos funcionales

| Requerimiento | Piden | Detalle / casos incluidos | Estado |
| --- | --- | --- | --- |
| ABMC simple | 4 | 5 entidades (solo ADMIN): Tags (/admin, TagController/TagService), Estudios (StudioController/StudioService), Plataformas con imagen (PlatformController/PlatformService), Tiendas (ShopController/ShopService) y Franquicias (FranchiseController/FranchiseService). | Cumple (5) |
| ABMC dependiente | 2 | 1) Juegos (depende de Tag, Studio, Platform, Shop y Franchise: GameController/GameService + /admin/game y /admin/game/edit/:id). 2) Usuarios (registro, perfil propio, listado/cambio de rol/baja por ADMIN en /admin/users y baja propia DELETE /users/me: UserController/UserService/AuthService). | Cumple |
| ABMC (todos los necesarios) | todos | Los 7 ABMC anteriores completos en front y back. Reseñas y Playlists se presentan como casos de uso. | Cumple |
| CU NO-ABMC (con regla restrictiva) | 2 | 1) Escribir una reseña: requiere login, puntaje 1–5 (@Min/@Max), máximo 1 reseña por usuario y juego (ReviewService + UNIQUE uk_review_author_game → 409) y solo el autor edita/borra (403). 2) Crear una playlist: requiere login, rechaza juegos repetidos (PlaylistService → 409), privacidad pública/privada controlada en servidor (isVisibleTo → 404 ajena) y solo el dueño edita/borra. | Cumple |
| CU complejo (nivel resumen, ≥2 eventos) | 2 | 1) Calificar y descubrir juegos: (a) usuario escribe/edita reseña y actualiza Game.getAverageRating(); (b) invitado filtra por estrellas/criterios y lee la reseña. 2) Armar y compartir colecciones: (a) usuario crea playlist privada; (b) la edita y pasa a pública; (c) otro usuario/invitado la ve en el perfil y abre sus juegos. | Cumple |
| Listado complejo (con filtros) | 2 | 1) Filtro combinado de juegos (/search-filters → GET /api/games/filter): 8 criterios en SQL con JPA Specifications (GameSpecifications.withFilters: tags, plataformas, estudios, franquicias, fechas y promedio de estrellas). 2) Listados con búsqueda en administración (usuarios /admin/users, juegos y catálogos simples). | Cumple |
| Niveles de acceso | 2 | 3 niveles: Invitado (sin login), USER y ADMIN. Control real en servidor (SecurityConfig + JwtAuthFilter leyendo el rol real de MariaDB + ownership en services) y guards en Angular (AdminGuard, UserProfileEditGuard). | Cumple |
| Manejo de errores | obligatorio | Back: jerarquía ApiException (404/403/409/400) + GlobalExceptionHandler (@RestControllerAdvice) cubriendo login 401, FK/UNIQUE 409, validaciones/JSON 400 y seguridad 401/403 con {message}. Front: ErrorNotifierService + ServerErrorInterceptor muestran avisos en pantalla (MatSnackBar). | Cumple |
| Requerimiento extra (grupos 3–4) | 1 | Cumplimos 3 extras: (1) Manejo de archivos (FileStorageService + uploads/ con UUID para portada, banner, plataforma y avatar), (2) Custom exceptions (ApiException + subclases) y (3) Log de errores rotativo en logs/wellplayed.log (Logback). | Cumple (3) |
| Publicar el sitio | obligatorio | Deploy en Oracle Cloud (MariaDB + back Spring Boot + front estático): front en https://wellplayed.click/ y back en https://back.wellplayed.click/api. | Cumple |

## Requisitos técnicos

| Requisito técnico | Dónde está cubierto en el sistema | Estado |
| --- | --- | --- |
| Java + orientación a objetos | Java 21 + Spring Boot 3.3.5. Entidades (@Entity en model/), herencia (ApiResponse extends ResponseEntity, JwtAuthFilter extends OncePerRequestFilter, jerarquía ApiException), interfaces (User implements UserDetails, WebConfig implements WebMvcConfigurer, repositorios JpaRepository), enums (UserRole, StudioType) y records para DTOs. | Cumple |
| Aplicación web cliente-servidor | Front Angular 17 (SPA en utn-dsw-front, rama main-java) consumiendo API REST Java (utn-java-back, rama main) por HTTP/JSON con CORS en SecurityConfig (CORS_ALLOWED_ORIGINS). | Cumple |
| Base de datos persistente | MariaDB con Spring Data JPA / Hibernate y pool HikariCP. 16 tablas validadas contra DER_v2. | Cumple |
| Acceso a datos adecuado (Prepared Statements) | Hibernate genera PreparedStatement parametrizados (?) en todas las consultas: derived queries (findByTitleContainingIgnoreCase) y Criteria API (GameSpecifications.withFilters). | Cumple |
| Arquitectura en capas | Controller (web/REST) → Service (reglas de negocio) → Repository (acceso a datos) → Model (dominio), más config/, jwt/, exception/ y dataTransfer/. | Cumple |
| Niveles de usuario (mín. 2) | Invitado (sin login), USER y ADMIN. Autorización real en servidor con SecurityConfig + JwtAuthFilter (lee el rol real desde MariaDB) + chequeos de dueño en services; AdminGuard y UserProfileEditGuard en Angular. | Cumple |
| Manejo de errores en tiempo de ejecución | Back: excepciones propias (ApiException: NotFound 404, Forbidden 403, Conflict 409, BusinessRule 400) + GlobalExceptionHandler (@RestControllerAdvice) con respuestas {message} y logs en logs/wellplayed.log. Front: ErrorNotifierService + ServerErrorInterceptor muestran avisos en pantalla. | Cumple |
| Validación del lado del cliente | Reactive Forms + Validators en registro (nick ≥4, email, contraseña de 8 o más caracteres con letras, números y un carácter especial), login, reseñas (score 1–5), juegos y perfil, más avisos de error del servidor en pantalla. | Cumple |
| Validación del lado del servidor | Bean Validation (@Valid, @NotBlank, @Size, @Email, @Min/@Max) en registro (contraseña fuerte con @StrongPassword, también al editar el usuario), reseñas y DTOs de Tag, Studio y Platform, más reglas en services (nick único 409, 1 reseña por juego 409, sin juegos repetidos en playlist 409, ownership 403). | Cumple |
| Publicado en servidor | Deploy en Oracle Cloud con MariaDB, back Spring Boot y front estático: https://wellplayed.click/ | Cumple |
