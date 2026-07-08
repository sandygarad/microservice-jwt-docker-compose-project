package com.auth.authService.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.auth.authService.dao.APIError;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserAllReadyPresentException.class)
	public ResponseEntity<APIError> handleUserPresentException(UserAllReadyPresentException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<APIError> handleInvalidCredentialsException(InvalidCredentialsException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.UNAUTHORIZED, request);
	}
	
	@ExceptionHandler(UsernameNotFoundException.class)
	public ResponseEntity<APIError> handleUserNotfoundException(UsernameNotFoundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.NOT_FOUND, request);
	}
	
	@ExceptionHandler(InvalidTokenException.class)
	public ResponseEntity<APIError> handleInvalidTokenException(InvalidTokenException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.UNAUTHORIZED, request);
	}
	
	@ExceptionHandler(TokenGenerationException.class)
	public ResponseEntity<APIError> handleTokenGenerationException(TokenGenerationException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors()
							.forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
		return ResponseEntity.badRequest().body(errors);
	}
	
	public ResponseEntity<APIError> buildError(String message, HttpStatus status, HttpServletRequest request){
		APIError errors = new APIError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI());
		return new ResponseEntity<>(errors, status);
	}
	
	@ExceptionHandler(JwtException.class)
	public ResponseEntity<APIError> handleJwtException(JwtException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIError> handleGenericExceptions(Exception ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
	}

}
