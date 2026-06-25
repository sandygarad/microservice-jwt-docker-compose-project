package com.inventory.inventory_service.feignclient;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;


@FeignClient(name = "product-service" , url = "${product.service.url}")
public interface ProductServiceClient {
	
	@GetMapping("/ecomapi/products/exists/sku/{skuCode}")
	//@CircuitBreaker(name = "productServiceCircuitBreaker" , fallbackMethod = "fallbackIsProductExists")
	//@Retry(name = "productServiceRetry")
	public ResponseEntity<Map<String, Boolean>> isProductExists(@PathVariable String skuCode);
	
	Logger logger = LoggerFactory.getLogger(ProductServiceClient.class);
	
	/*
	 * default boolean fallbackIsProductExists(String skuCode, Throwable throwable)
	 * { logger.
	 * error("FallBack method called due to an error while checking product existance for SKU {}. ERROR: {}"
	 * , skuCode, throwable); return false; }
	 */

}
