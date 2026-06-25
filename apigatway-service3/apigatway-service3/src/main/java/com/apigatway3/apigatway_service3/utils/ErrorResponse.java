package com.apigatway3.apigatway_service3.utils;

public class ErrorResponse {
	
	private int status;
	private String message;
	private String error;
	public ErrorResponse(int status, String message, String error) {
		super();
		this.status = status;
		this.message = message;
		this.error = error;
	}
	
	public int getStatus() {
		return status;
	}
	
	public String getMessage() {
		return message;
	}
	
	public String getError() {
		return error;
	}

}
