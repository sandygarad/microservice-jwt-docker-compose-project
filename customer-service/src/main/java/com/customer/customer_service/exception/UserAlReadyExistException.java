package com.customer.customer_service.exception;

public class UserAlReadyExistException extends RuntimeException{
	
	public UserAlReadyExistException(String message) {
		super(message);
	}

}
