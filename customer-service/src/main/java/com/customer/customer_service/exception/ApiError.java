package com.customer.customer_service.exception;

import java.time.LocalDateTime;

public class ApiError {
	
	private String message;
	private int status;
	private String error;
	private String path;
	private LocalDateTime timeStamp;
	
	public ApiError() {
		
	}

	public ApiError(String message, int status, String error, String path, LocalDateTime timeStamp) {
		super();
		this.message = message;
		this.status = status;
		this.error = error;
		this.path = path;
		this.timeStamp = timeStamp;
	}
	
	public String getMessage() {
		return message;
	}
	public int getStatus() {
		return status;
	}
	public String getError() {
		return error;
	}
	public String getPath() {
		return path;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}

}
