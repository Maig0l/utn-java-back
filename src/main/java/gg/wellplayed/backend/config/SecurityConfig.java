package gg.wellplayed.backend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.fasterxml.jackson.databind.ObjectMapper;

import gg.wellplayed.backend.dataTransfer.api.Message;
import gg.wellplayed.backend.jwt.JwtAuthFilter;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
	@Autowired
	ServletContext servletContext;
	
	@Autowired
	private final JwtAuthFilter jwtAuthFilter;
	@Autowired
	private final AuthenticationProvider authProvider;
	@Autowired
	private final ObjectMapper objectMapper;

	// Orígenes del front que pueden llamar a la API (separados por coma). Se configura con
	// la variable de entorno CORS_ALLOWED_ORIGINS; por defecto sólo el front en desarrollo
	@Value("${app.cors.allowed-origins}")
	private List<String> allowedOrigins;


	@PostConstruct
	private String getContextPath() {
		return servletContext.getContextPath();
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(csrf ->
					csrf.disable()
				)
				.cors(cors -> cors.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(authRequest ->
					authRequest
						.requestMatchers(HttpMethod.POST, "/users", "/users/login").permitAll()
						.requestMatchers(HttpMethod.GET, "/users/by-nick/**", "/users/*/reviews").permitAll()
						// Gestión de usuarios: sólo ADMIN (listar, cambiar rol, dar de baja).
						// Va antes de las reglas genéricas de /users/**, porque se aplica la primera que coincide
						.requestMatchers(HttpMethod.GET, "/users").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.PATCH, "/users/*/role").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/users/me").authenticated()
						.requestMatchers(HttpMethod.DELETE, "/users/*").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.GET, "/users/**").authenticated()
						.requestMatchers(HttpMethod.PUT, "/users/**").authenticated()
						.requestMatchers(HttpMethod.PATCH, "/users/**").authenticated()

						// Catálogo (games/tags/studios/platforms/shops/franchises): sólo ADMIN puede mutar
						.requestMatchers(HttpMethod.POST, "/games", "/tags", "/studios", "/platforms", "/shops", "/franchises").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.POST, "/games/*/shops", "/games/*/studios", "/games/*/platforms", "/games/*/pictures").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.PUT, "/games/*", "/tags/*", "/studios/*", "/platforms/*", "/shops/*", "/franchises/*").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.PATCH, "/games/*", "/games/*/uploads/*", "/platforms/*", "/platforms/*/upload", "/tags/*", "/studios/*", "/shops/*", "/franchises/*").hasAuthority("ADMIN")
						.requestMatchers(HttpMethod.DELETE, "/games/*", "/tags/*", "/studios/*", "/platforms/*", "/shops/*", "/franchises/*").hasAuthority("ADMIN")

						// Playlists y reviews: hay que estar autenticado; el ownership se valida en el controller
						.requestMatchers(HttpMethod.POST, "/playlists").authenticated()
						.requestMatchers(HttpMethod.PUT, "/playlists/*").authenticated()
						.requestMatchers(HttpMethod.PATCH, "/playlists/*").authenticated()
						.requestMatchers(HttpMethod.DELETE, "/playlists/*").authenticated()
						.requestMatchers(HttpMethod.POST, "/reviews").authenticated()
						.requestMatchers(HttpMethod.PUT, "/reviews/*").authenticated()
						.requestMatchers(HttpMethod.PATCH, "/reviews/*").authenticated()
						.requestMatchers(HttpMethod.DELETE, "/reviews/*").authenticated()

						.anyRequest().permitAll()
				)
				.exceptionHandling(exceptions ->
					exceptions
						// Sin login (o con un token inválido) en una ruta protegida: 401
						.authenticationEntryPoint((request, response, e) ->
							writeMessage(response, HttpStatus.UNAUTHORIZED, "Unauthorized"))
						// Logueado pero sin el rol necesario (por ejemplo, un USER creando un tag): 403
						.accessDeniedHandler((request, response, e) ->
							writeMessage(response, HttpStatus.FORBIDDEN, "Forbidden"))
				)
				.sessionManagement(sessionMgr ->
					sessionMgr
						.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				)
				.authenticationProvider(authProvider)
				.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
				.build();
		
	}
	
	// Estas respuestas las arma Spring Security antes de llegar a los controllers, así que no pasan
	// por GlobalExceptionHandler: se escribe a mano el mismo formato {message} que ApiResponse
	private void writeMessage(HttpServletResponse response, HttpStatus status, String message) throws IOException {
		response.setStatus(status.value());
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);
		response.setCharacterEncoding("UTF-8");
		objectMapper.writeValue(response.getWriter(), new Message(message));
	}

	@Bean
	UrlBasedCorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(allowedOrigins);
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
		// Permitir headers para las pre-flight requests
		// Esto hace que no falle el post
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setExposedHeaders(Arrays.asList("x-auth-token"));
        configuration.setMaxAge(3600L);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);

		return source;
	}
}
