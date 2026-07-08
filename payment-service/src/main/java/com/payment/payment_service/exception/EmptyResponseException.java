package com.payment.payment_service.exception;

public class EmptyResponseException extends RuntimeException{
	
	public EmptyResponseException(String message) {
		super(message);
	}

}
