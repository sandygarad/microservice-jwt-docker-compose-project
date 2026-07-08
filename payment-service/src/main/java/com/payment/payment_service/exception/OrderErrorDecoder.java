package com.payment.payment_service.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class OrderErrorDecoder implements ErrorDecoder{

	@Override
	public Exception decode(String methodKey, Response response) {
		
		switch (response.status()) {
		case 404: {
			
			return new OrderNotFoundException("Order not found for given order number");
		}
		case 409:{
			return new InsufficientFundException("Currently Insufficent fund, please add fund and try placing order");
		}
		case 503:{
			return new OrderServiceException("Order Service unavailable");
		}
		default:
			return new OrderServiceException("Order Service call failed");
		}
	}
	
	

}
