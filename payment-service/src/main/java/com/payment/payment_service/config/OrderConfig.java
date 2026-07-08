package com.payment.payment_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.payment.payment_service.exception.OrderErrorDecoder;

import feign.codec.ErrorDecoder;

@Configuration
public class OrderConfig {
	
	@Bean
	public ErrorDecoder errorDecoder() {
		return new OrderErrorDecoder();
	}

}
