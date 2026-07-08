package com.product.product_service.dao;

public class ApiResponse {
	
	private boolean success;
	private String message;
	public ApiResponse(boolean success, String message) {
		super();
		this.success = success;
		this.message = message;
	}
	
	public boolean getSuccess() {
		return success;
	}
	
	public String getNessage() {
		return message;
	}

}
