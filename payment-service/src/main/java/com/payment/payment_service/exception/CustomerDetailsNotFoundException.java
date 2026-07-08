package com.payment.payment_service.exception;

public class CustomerDetailsNotFoundException extends RuntimeException{
	
	public CustomerDetailsNotFoundException(String message) {
		super(message);
	}

}
