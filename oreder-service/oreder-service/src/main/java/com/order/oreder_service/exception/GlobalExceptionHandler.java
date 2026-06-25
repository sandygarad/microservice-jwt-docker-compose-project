package com.order.oreder_service.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.order.oreder_service.dto.APIError;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<APIError> handleOutOfStockException(ProductNotFoundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.NOT_FOUND, request);
	}
	
	@ExceptionHandler(InsufficientInventoryException.class)
	public ResponseEntity<APIError> handleInsufficientInventoryException(InsufficientInventoryException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(feign.RetryableException.class)
	public ResponseEntity<APIError> handleRetryableException(
	        feign.RetryableException ex,
	        HttpServletRequest request) {

	    return buildError(
	            "Inventory service is unavailable",
	            HttpStatus.SERVICE_UNAVAILABLE,
	            request);
	}
	
	@ExceptionHandler(InventoryServiceException.class)
	public ResponseEntity<APIError> handleInventoryServiceException(InventoryServiceException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.SERVICE_UNAVAILABLE, request);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex){
		Map<String, String> errors = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors()
		.forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
		return ResponseEntity.badRequest().body(errors);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIError> handleGenericException(Exception ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	public ResponseEntity<APIError> buildError(String message, HttpStatus status, HttpServletRequest request){
		APIError error = new APIError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI());
		return new ResponseEntity<>(error,status);
	}

}
