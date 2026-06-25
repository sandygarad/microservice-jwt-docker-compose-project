package com.order.oreder_service.feignClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.order.oreder_service.config.FeignConfig;
import com.order.oreder_service.dto.StockCheckResponse;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@FeignClient(name = "inventory-service", url = "${inventory.service.url}", configuration = FeignConfig.class)
public interface InventoryClient {
	
	@GetMapping("/ecomapi/inventory/check")
	//@CircuitBreaker(name = "inventory", fallbackMethod = "fallbackMethod")
	//@Retry(name = "inventory")
	public ResponseEntity<StockCheckResponse>  isInStock(@RequestParam @NotBlank String skuCode, @RequestParam @Positive int quantity);
	
	Logger logger = LoggerFactory.getLogger(InventoryClient.class);
	/*
	 * default boolean fallbackMethod(String skuCode, int quantity, Throwable
	 * throwable) { logger.
	 * error("fallbackMethod called due to an error while checking skuCode {}, quantity {}, throwable {} "
	 * , skuCode, quantity,throwable); return false; }
	 */

}
