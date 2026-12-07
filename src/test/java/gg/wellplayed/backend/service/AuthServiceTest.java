package gg.wellplayed.backend.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import gg.wellplayed.backend.dataTransfer.auth.LoginRequest;
import gg.wellplayed.backend.dataTransfer.auth.RegistrationRequest;
import gg.wellplayed.backend.exception.ConflictException;
import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.model.UserRole;
import gg.wellplayed.backend.repository.UserRepository;

// Test unitario: repositorio, JWT y autenticación son mocks, no hace falta base de datos
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

	@Mock
	UserRepository userRepository;
	@Mock
	JwtService jwtService;
	@Mock
	AuthenticationManager authManager;
	@Mock
	PasswordEncoder passwordEncoder;

	@InjectMocks
	AuthService authService;

	@Test
	void registerRejectsANickThatIsAlreadyTaken() {
		when(userRepository.existsByNick("luciano")).thenReturn(true);

		assertThrows(ConflictException.class,
			() -> authService.register(new RegistrationRequest("luciano", "l@mail.com", "Demo1234")));
		verify(userRepository, never()).save(any());
	}

	@Test
	void registerCreatesAUserWithHashedPasswordAndNeverAsAdmin() {
		when(userRepository.existsByNick("nuevo")).thenReturn(false);
		when(passwordEncoder.encode("Demo1234")).thenReturn("hash-bcrypt");
		when(jwtService.getToken(any(User.class))).thenReturn("el-token");

		String token = authService.register(new RegistrationRequest("nuevo", "n@mail.com", "Demo1234"));

		ArgumentCaptor<User> saved = ArgumentCaptor.forClass(User.class);
		verify(userRepository).save(saved.capture());
		assertEquals("hash-bcrypt", saved.getValue().getHashedPassword());
		// Todo el que se registra es USER: el ADMIN solo se asigna después
		assertEquals(UserRole.USER, saved.getValue().getRole());
		assertEquals("el-token", token);
	}

	@Test
	void loginReturnsATokenWhenCredentialsAreValid() {
		User user = User.builder().id(2L).nick("luciano").role(UserRole.USER).build();
		when(userRepository.findByNick("luciano")).thenReturn(Optional.of(user));
		when(jwtService.getToken(user)).thenReturn("el-token");

		String token = authService.login(new LoginRequest("luciano", "Demo1234"));

		verify(authManager).authenticate(new UsernamePasswordAuthenticationToken("luciano", "Demo1234"));
		assertEquals("el-token", token);
	}

	@Test
	void loginWithWrongCredentialsDoesNotIssueAToken() {
		when(authManager.authenticate(any())).thenThrow(new BadCredentialsException("bad"));

		assertThrows(BadCredentialsException.class,
			() -> authService.login(new LoginRequest("luciano", "mala")));
		verify(jwtService, never()).getToken(any());
	}
}
