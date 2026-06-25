package com.auth.authService.dao;

import jakarta.validation.constraints.NotBlank;

public class AuthRequest {
	
	@NotBlank(message = "Username must not be empty")
	private String username;
	
	@NotBlank(message = "Password must not be blank")
	private String password;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
