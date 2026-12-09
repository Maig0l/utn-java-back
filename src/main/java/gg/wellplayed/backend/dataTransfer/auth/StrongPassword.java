package gg.wellplayed.backend.dataTransfer.auth;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.ReportAsSingleViolation;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Fortaleza de la contraseña, igual que el formulario de registro del front:
// al menos 8 caracteres, con letras, números y algún carácter especial.
// Un null se acepta (en PUT/PATCH significa "no cambiar la contraseña");
// en el registro se exige aparte con @NotBlank
@Documented
@Constraint(validatedBy = {})
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@ReportAsSingleViolation
@Size(min = 8)
@Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z\\d]).*$")
public @interface StrongPassword {
	String message() default "Password must have at least 8 characters, including letters, numbers and special characters";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
