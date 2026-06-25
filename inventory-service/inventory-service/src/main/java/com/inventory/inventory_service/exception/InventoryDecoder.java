package com.inventory.inventory_service.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class InventoryDecoder implements ErrorDecoder{

	@Override
	public Exception decode(String methodKey, Response response) {
		switch (response.status()) {
		case 404: {
			
			return new ProductNotFoundException("Product not found in inventory");
		}
		
		case 409: {
			return new InsufficientInventoryException("Insufficient Inventory");
		}
		
		case 503: {
			return new InventoryServiceException("Inventory Service Unavailable");
		}
		
		default:
			throw new InventoryServiceException("Inventory Service call failed");
		}
	}
	
	

}
