package com.auth.authService.dao;

public record AuthResponse(
		
		String token,
		String username,
		String email) {

}
