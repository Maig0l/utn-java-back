package gg.wellplayed.backend.exception;

import org.springframework.http.HttpStatus;

// Los datos son válidos pero violan una regla de negocio
public class BusinessRuleException extends ApiException {
	public BusinessRuleException(String message) {
		super(message, HttpStatus.BAD_REQUEST);
	}
}
