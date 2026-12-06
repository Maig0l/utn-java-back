package gg.wellplayed.backend.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

/**
 * Base de las excepciones propias de la API.
 *
 * <p>
 * Cada subclase fija el status HTTP con el que se responde. El
 * {@link gg.wellplayed.backend.config.GlobalExceptionHandler} las atrapa a
 * todas y las convierte en un ApiResponse con ese status y el mensaje.
 * </p>
 */
@Getter
public abstract class ApiException extends RuntimeException {
	private final HttpStatus status;

	protected ApiException(String message, HttpStatus status) {
		super(message);
		this.status = status;
	}
}
