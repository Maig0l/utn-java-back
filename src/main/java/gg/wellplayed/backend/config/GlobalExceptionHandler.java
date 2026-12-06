package gg.wellplayed.backend.config;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import gg.wellplayed.backend.dataTransfer.api.ApiResponse;
import gg.wellplayed.backend.exception.ApiException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// Excepciones propias (paquete exception): cada una ya trae su status HTTP
	@ExceptionHandler(ApiException.class)
	public ApiResponse handleApiException(ApiException e) {
		return new ApiResponse(e.getMessage(), e.getStatus());
	}

	// Red de seguridad para los controllers que resuelven un id (propio o de una
	// relación referenciada en el body) sin envolverlo en su propio try/catch —
	// sin esto, un id inexistente revienta con 500 y sin mensaje en vez de un 404.
	@ExceptionHandler(NoSuchElementException.class)
	public ApiResponse handleNotFound(NoSuchElementException e) {
		return new ApiResponse("Recurso no encontrado", HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ApiResponse handleForbidden(AccessDeniedException e) {
		return new ApiResponse("Forbidden", HttpStatus.FORBIDDEN);
	}

	// Login con nick o contraseña incorrectos: 401 con mensaje genérico (no revela cuál falló)
	@ExceptionHandler(BadCredentialsException.class)
	public ApiResponse handleBadCredentials(BadCredentialsException e) {
		return new ApiResponse("Invalid nick or password", HttpStatus.UNAUTHORIZED);
	}

	// La base rechaza la operación por una restricción: típicamente borrar algo que otro
	// registro referencia por clave foránea (un tag que usan juegos), o un valor UNIQUE repetido
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ApiResponse handleDataIntegrity(DataIntegrityViolationException e) {
		return new ApiResponse("Operation not allowed: the record is in use by other records or is duplicated", HttpStatus.CONFLICT);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ApiResponse handleValidation(MethodArgumentNotValidException e) {
		String message = e.getBindingResult().getFieldErrors().stream()
			.map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
			.collect(Collectors.joining(", "));
		return new ApiResponse(message, HttpStatus.BAD_REQUEST);
	}

	// Parámetro de ruta o query con un valor que no se puede convertir al tipo esperado
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ApiResponse handleTypeMismatch(MethodArgumentTypeMismatchException e) {
		return new ApiResponse("Invalid value for parameter '" + e.getName() + "'", HttpStatus.BAD_REQUEST);
	}

	// Body JSON ausente, mal formado o con campos de tipo incompatible
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ApiResponse handleUnreadableBody(HttpMessageNotReadableException e) {
		return new ApiResponse("Malformed JSON request", HttpStatus.BAD_REQUEST);
	}
}
