package com.apigatway3.apigatway_service3.exception;

public class MissingHeaderException extends RuntimeException{
	
	public MissingHeaderException(String message) {
		super(message);
	}
	
	public MissingHeaderException(String message, Throwable ex) {
		super(message, ex);
	}

}
