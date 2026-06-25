package com.apigatway3.apigatway_service3.exception;

import java.time.LocalDateTime;

public class APIError {
	
	private LocalDateTime timeStamp;
	private int status;
	private String error;
	private String message;
	private String path;
	public APIError(LocalDateTime timeStamp, int status, String error, String message, String path) {
		super();
		this.timeStamp = timeStamp;
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
	}
	
	public LocalDateTime getLocalDateTime() {
		return timeStamp;
	}
	
	public int getStatus() {
		return status;
	}
	
	public String getError() {
		return error;
	}
	
	public String getMessage() {
		return message;
	}
	
	public String getPath() {
		return path;
	}

}
