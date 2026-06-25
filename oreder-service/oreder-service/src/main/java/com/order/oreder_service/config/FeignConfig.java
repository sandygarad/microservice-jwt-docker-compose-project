package com.order.oreder_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.order.oreder_service.exception.InventoryErrorDecoder;

import feign.codec.ErrorDecoder;

@Configuration
public class FeignConfig {
	
	@Bean
	public ErrorDecoder errorDecoder() {
		return new InventoryErrorDecoder();
	}

}
