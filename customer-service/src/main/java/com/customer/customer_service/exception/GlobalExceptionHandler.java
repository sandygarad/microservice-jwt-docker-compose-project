package com.customer.customer_service.exception;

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
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ApiError> handleCustomerNotFoundException(CustomerNotFoundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.NOT_FOUND, request);
	}
	
	@ExceptionHandler(UserAlReadyExistException.class)
	public ResponseEntity<ApiError> handle(UserAlReadyExistException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(InsufficientFundException.class)
	public ResponseEntity<ApiError> handleInsufficientFundException(InsufficientFundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request){
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
			.forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
		return ResponseEntity.badRequest().body(errors);
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGenericExceptions(Exception ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	public ResponseEntity<ApiError> buildError(String message, HttpStatus status, HttpServletRequest request){
		ApiError errors = new ApiError(message, status.value(), status.getReasonPhrase(), request.getRequestURI(), LocalDateTime.now());
		return new ResponseEntity<>(errors, status);
	}
	

}
