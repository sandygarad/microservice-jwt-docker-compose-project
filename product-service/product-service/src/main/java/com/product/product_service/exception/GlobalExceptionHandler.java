package com.product.product_service.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.product.product_service.dao.APIError;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<APIError> handleProductNotFound(ProductNotFoundException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.NOT_FOUND, request);
	}
	
	@ExceptionHandler(ProductAlreadyPresentException.class)
	public ResponseEntity<APIError> handleDuplicateProduct(ProductAlreadyPresentException ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.CONFLICT, request);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex){
		Map<String, String> error = new HashMap<String, String>();
		ex.getBindingResult().getFieldErrors()
			.forEach(err -> error.put(err.getField(), err.getDefaultMessage()));
		return ResponseEntity.badRequest().body(error);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<APIError> handleGenericErrors(Exception ex, HttpServletRequest request){
		return buildError(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR, request);
	}
	
	private ResponseEntity<APIError> buildError(String message, HttpStatus status, HttpServletRequest request){
		APIError error = new APIError(LocalDateTime.now(), status.value(), status.getReasonPhrase(), message, request.getRequestURI());
		return new ResponseEntity<>(error,status);
	}

}
