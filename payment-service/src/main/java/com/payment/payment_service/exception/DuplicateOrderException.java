package com.payment.payment_service.exception;

public class DuplicateOrderException extends RuntimeException {
	
	public DuplicateOrderException(String message) {
		super(message);
	}

}
