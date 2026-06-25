package com.product.product_service.exception;

public class ProductAlreadyPresentException extends RuntimeException {
	
	public ProductAlreadyPresentException(String message) {
		super(message);
	}

}
