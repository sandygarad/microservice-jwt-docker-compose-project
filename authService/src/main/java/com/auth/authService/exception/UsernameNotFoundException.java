package com.auth.authService.exception;

public class UsernameNotFoundException extends RuntimeException{
	
	public UsernameNotFoundException(String message) {
		super(message);
	}

}
