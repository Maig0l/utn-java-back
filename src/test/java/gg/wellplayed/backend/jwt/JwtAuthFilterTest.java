package gg.wellplayed.backend.jwt;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import gg.wellplayed.backend.service.JwtService;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;

// Test unitario del filtro: JwtService y UserDetailsService son mocks
@ExtendWith(MockitoExtension.class)
class JwtAuthFilterTest {

	@Mock
	JwtService jwtService;

	@Mock
	UserDetailsService userDetailsService;

	@Mock
	FilterChain filterChain;

	@InjectMocks
	JwtAuthFilter jwtAuthFilter;

	@AfterEach
	void clearContext() {
		SecurityContextHolder.clearContext();
	}

	@Test
	void malformedTokenContinuesAsAnonymous() throws Exception {
		MockHttpServletRequest request = new MockHttpServletRequest();
		request.addHeader("Authorization", "Bearer abc.def.ghi");
		MockHttpServletResponse response = new MockHttpServletResponse();
		when(jwtService.getNickFromToken("abc.def.ghi")).thenThrow(new MalformedJwtException("Malformed token"));

		jwtAuthFilter.doFilter(request, response, filterChain);

		verify(filterChain).doFilter(request, response);
		assertNull(SecurityContextHolder.getContext().getAuthentication());
	}

	@Test
	void tokenOfMissingUserContinuesAsAnonymous() throws Exception {
		MockHttpServletRequest request = new MockHttpServletRequest();
		request.addHeader("Authorization", "Bearer token-of-ghost");
		MockHttpServletResponse response = new MockHttpServletResponse();
		when(jwtService.getNickFromToken("token-of-ghost")).thenReturn("ghost");
		when(userDetailsService.loadUserByUsername("ghost")).thenThrow(new UsernameNotFoundException("User not found"));

		jwtAuthFilter.doFilter(request, response, filterChain);

		verify(filterChain).doFilter(request, response);
		assertNull(SecurityContextHolder.getContext().getAuthentication());
	}
}
