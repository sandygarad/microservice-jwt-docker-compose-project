package com.payment.payment_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.payment.payment_service.exception.CustomerServiceErrorDecoder;

import feign.codec.ErrorDecoder;

@Configuration
public class CustomerConfig {
	
	@Bean
	public ErrorDecoder decoder() {
		return new CustomerServiceErrorDecoder();
	}

}
