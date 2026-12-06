package gg.wellplayed.backend.exception;

import org.springframework.http.HttpStatus;

// Choca con algo que ya existe: un duplicado (nick, reseña repetida) o una entidad en uso
public class ConflictException extends ApiException {
	public ConflictException(String message) {
		super(message, HttpStatus.CONFLICT);
	}
}
