package com.customer.customer_service.dto;

public class RegisterResponse {

	private Long userId;
	private String username;

	public RegisterResponse() {

	}

	public RegisterResponse(Long userId, String username) {
		super();
		this.userId = userId;
		this.username = username;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Long getUserId() {
		return userId;
	}

	public String getUsername() {
		return username;
	}

}
