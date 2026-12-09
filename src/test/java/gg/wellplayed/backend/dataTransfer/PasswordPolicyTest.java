package gg.wellplayed.backend.dataTransfer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import gg.wellplayed.backend.dataTransfer.auth.RegistrationRequest;
import gg.wellplayed.backend.dataTransfer.user.UserPatchDTO;
import gg.wellplayed.backend.dataTransfer.user.UserPutDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

class PasswordPolicyTest {

	private static Validator validator;

	@BeforeAll
	static void setUp() {
		validator = Validation.buildDefaultValidatorFactory().getValidator();
	}

	private Set<ConstraintViolation<RegistrationRequest>> validateRegistration(String password) {
		return validator.validate(new RegistrationRequest("ricardo", "ricardo@example.com", password));
	}

	@ParameterizedTest
	@ValueSource(strings = { "Demo123!", "abc12345#", "pass word 1" })
	void registrationAcceptsStrongPassword(String password) {
		assertTrue(validateRegistration(password).isEmpty());
	}

	// Muy corta, sin números, sin letras o sin carácter especial
	@ParameterizedTest
	@ValueSource(strings = { "Ab1!", "aaaaaaaa", "12345678", "Demo1234", "!!!!1111", "abcdefg!" })
	void registrationRejectsWeakPassword(String password) {
		Set<ConstraintViolation<RegistrationRequest>> violations = validateRegistration(password);
		assertEquals(1, violations.size());
		assertEquals("password", violations.iterator().next().getPropertyPath().toString());
	}

	@Test
	void registrationRequiresPassword() {
		assertEquals(1, validateRegistration(null).size());
	}

	@Test
	void patchWithoutPasswordIsValid() {
		UserPatchDTO dto = new UserPatchDTO(null, null, null, null, "bio", null, null);
		assertTrue(validator.validate(dto).isEmpty());
	}

	@Test
	void patchWithWeakPasswordIsRejected() {
		UserPatchDTO dto = new UserPatchDTO(null, null, "12345678", null, null, null, null);
		assertEquals(1, validator.validate(dto).size());
	}

	@Test
	void putWithWeakPasswordIsRejected() {
		UserPutDTO dto = new UserPutDTO("ricardo", "ricardo@example.com", "", null, null, null, null);
		assertEquals(1, validator.validate(dto).size());
	}
}
