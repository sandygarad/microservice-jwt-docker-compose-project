package com.payment.payment_service.exception;

public class IdempotencyKeyExistsException extends RuntimeException{
	
	public IdempotencyKeyExistsException(String message) {
		super(message);
	}

}
