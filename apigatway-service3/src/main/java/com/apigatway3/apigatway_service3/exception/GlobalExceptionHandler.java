package com.apigatway3.apigatway_service3.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(InvalidAuthorizationHeaderFormatException.class)
	public ResponseEntity<APIError> handleInvalidAuthorizationHeaderFormatException(InvalidAuthorizationHeaderFormatException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler(UnAthorizedAccessException.class)
	public ResponseEntity<APIError> handleUnAthorizedAccessException(UnAthorizedAccessException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.UNAUTHORIZED, request);
	}
	
	@ExceptionHandler(MissingHeaderException.class)
	public ResponseEntity<APIError> handleMissingHeaderException(MissingHeaderException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors()
					.forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
		return ResponseEntity.badRequest().body(errors);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIError> handleGenericExceptions(Exception ex, HttpServletRequest request){
		return buildError("An unexpected error occurs", HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	public ResponseEntity<APIError> buildError(String message, HttpStatus status, HttpServletRequest request){
		APIError errors = new APIError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI());
		return new ResponseEntity<>(errors, status);
		
	}
	

}
