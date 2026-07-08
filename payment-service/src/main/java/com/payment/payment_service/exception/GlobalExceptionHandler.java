package com.payment.payment_service.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.payment.payment_service.dto.ApiError;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmptyResponseException.class)
	public ResponseEntity<ApiError> handleEmptyResponseException(EmptyResponseException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.NO_CONTENT, request);
	}
	
	@ExceptionHandler(InsufficientFundException.class)
	public ResponseEntity<ApiError> handleInsufficientFundException(InsufficientFundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
	}
	
	@ExceptionHandler(DuplicateOrderException.class)
	public ResponseEntity<ApiError> handleDuplicateOrderException(DuplicateOrderException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ApiError> handleOrderNotFoundException(OrderNotFoundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.NOT_FOUND, request);
	}
	
	@ExceptionHandler(IdempotencyKeyExistsException.class)
	public ResponseEntity<ApiError> handleIdempotencyKeyExistsException(IdempotencyKeyExistsException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(CustomerServiceException.class)
	public ResponseEntity<ApiError> handle(CustomerServiceException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.SERVICE_UNAVAILABLE, request);
	}
	
	@ExceptionHandler(OrderServiceException.class)
	public ResponseEntity<ApiError> handleOrderServiceException(OrderServiceException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.SERVICE_UNAVAILABLE, request);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGenericException(Exception ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request){
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors()
				.forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
		return ResponseEntity.badRequest().body(errors);
	}
	
	public ResponseEntity<ApiError> buildError(String message, HttpStatus status, HttpServletRequest request){
		ApiError error = new ApiError(LocalDateTime.now(), message, status.getReasonPhrase(), request.getRequestURI(), status.value());
		return new ResponseEntity<>(error, status);
	}

}
