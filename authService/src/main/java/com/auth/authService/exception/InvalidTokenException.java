package com.auth.authService.exception;

public class InvalidTokenException extends RuntimeException {
	
	public InvalidTokenException(String message) {
		super(message);
	}
	
	public InvalidTokenException(String message, Throwable throwable) {
		super(message, throwable);
	}

}
