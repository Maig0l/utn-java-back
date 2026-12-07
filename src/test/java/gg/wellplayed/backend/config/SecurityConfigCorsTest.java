package gg.wellplayed.backend.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.cors.CorsConfiguration;

// Test unitario: sólo se arma la configuración de CORS, no hace falta levantar Spring
class SecurityConfigCorsTest {

	private CorsConfiguration corsFor(List<String> origins) {
		SecurityConfig config = new SecurityConfig(null, null, null);
		ReflectionTestUtils.setField(config, "allowedOrigins", origins);
		return config.corsConfigurationSource().getCorsConfigurations().get("/**");
	}

	@Test
	void onlyTheConfiguredOriginsAreAllowed() {
		CorsConfiguration cors = corsFor(List.of("http://localhost:4200", "https://wellplayed.example"));

		assertEquals("http://localhost:4200", cors.checkOrigin("http://localhost:4200"));
		assertEquals("https://wellplayed.example", cors.checkOrigin("https://wellplayed.example"));
	}

	@Test
	void anyOtherOriginIsRejected() {
		CorsConfiguration cors = corsFor(List.of("http://localhost:4200"));

		assertEquals(null, cors.checkOrigin("https://evil.example"));
		assertFalse(cors.getAllowedOrigins().contains("*"));
	}
}
