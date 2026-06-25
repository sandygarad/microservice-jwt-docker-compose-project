package com.order.oreder_service.exception;

public class FeignClientException extends RuntimeException{
	
	public FeignClientException(String message) {
		super(message);
	}

}
