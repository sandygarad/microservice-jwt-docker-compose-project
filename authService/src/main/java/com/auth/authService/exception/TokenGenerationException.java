package com.auth.authService.exception;

public class TokenGenerationException extends RuntimeException {
	
	public TokenGenerationException(String message) {
		super(message);
	}
	public TokenGenerationException(String message, Throwable throwable) {
		super(message, throwable);
	}

}
