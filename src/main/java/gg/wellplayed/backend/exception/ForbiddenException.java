package gg.wellplayed.backend.exception;

import org.springframework.http.HttpStatus;

// El usuario está logueado pero no puede hacer esa acción (no es el dueño o no tiene el rol)
public class ForbiddenException extends ApiException {
	public ForbiddenException(String message) {
		super(message, HttpStatus.FORBIDDEN);
	}
}
