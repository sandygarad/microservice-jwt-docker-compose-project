package com.payment.payment_service.dto;

import java.time.LocalDateTime;

public class ApiError {
	
	private LocalDateTime timeStamp;
	private String message;
	private String  path;
	private String error;
	private int status;
	public ApiError(LocalDateTime timeStamp, String message, String path, String error, int status) {
		super();
		this.timeStamp = timeStamp;
		this.message = message;
		this.path = path;
		this.error = error;
		this.status = status;
	}
	
	public LocalDateTime getTimeStamp() {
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
