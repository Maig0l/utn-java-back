package gg.wellplayed.backend.dataTransfer.auth;

import gg.wellplayed.backend.model.User;
import gg.wellplayed.backend.model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.security.crypto.bcrypt.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationRequest {
	// Mismas reglas que el formulario de registro del front
	@NotBlank(message = "Nick is required")
	@Size(min = 4, message = "Nick must have at least 4 characters")
	String nick;
	@NotBlank(message = "Email is required")
	@Email(message = "Email is not valid")
	String email;
	// Password comes in plaintext to the server
	// (encrypted in the way via TLS (IF the site run on httpS), and gets hashed w/ bcrypt here)
	@NotBlank(message = "Password is required")
	@Size(min = 8, message = "Password must have at least 8 characters")
	String password;
	
	public User parseToUser() {
		String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
		
		User user = new User();
		user.setNick(nick);
		user.setEmail(email);
		user.setHashedPassword(hashedPassword);
		user.setRole(UserRole.USER);
		return user;
	}
}
