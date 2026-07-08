package com.payment.payment_service.exception;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomerServiceErrorDecoder implements ErrorDecoder{

	@Override
	public Exception decode(String methodKey, Response response) {
		switch (response.status()){
		case 404: {
			
			return new CustomerDetailsNotFoundException("Customer details not found in database");
		}
		case 409: {
			return new CustomerServiceException("Conflict in fetching Customer details");
		}
		case 502: {
			return new CustomerServiceException("Customer Service unavialable");
		}
		default:
			return new CustomerServiceException("Customer Service call failed");
		}
	}
	
	

}
