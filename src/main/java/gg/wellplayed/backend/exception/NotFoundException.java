package gg.wellplayed.backend.exception;

import org.springframework.http.HttpStatus;

// El recurso pedido no existe (por ejemplo, un id inexistente)
public class NotFoundException extends ApiException {
	public NotFoundException(String message) {
		super(message, HttpStatus.NOT_FOUND);
	}
}
