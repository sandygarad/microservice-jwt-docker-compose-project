package com.apigatway3.apigatway_service3.exception;

public class InvalidAuthorizationHeaderFormatException extends RuntimeException {
	
	public InvalidAuthorizationHeaderFormatException(String message) {
		super(message);
	}
	
	public InvalidAuthorizationHeaderFormatException(String message, Throwable ex) {
		super(message, ex);
	}

}
