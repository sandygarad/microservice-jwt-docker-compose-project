package com.payment.payment_service.feign;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.payment.payment_service.config.CustomerConfig;
import com.payment.payment_service.dto.CurrentBalanceAndIdempotencyKeyResponse;
import com.payment.payment_service.dto.UpdateBalanceRequest;
import com.payment.payment_service.dto.UpdateBalanceResponse;

import jakarta.validation.Valid;

@FeignClient(name = "customer-service", url = "${customer.service.url}", path = "/ecomapi/customer", configuration = CustomerConfig.class)
public interface CustomerServiceClient {
	
	@PutMapping("/udateBalance")
	public UpdateBalanceResponse updateBalance(@RequestBody @Valid UpdateBalanceRequest updateRequest);
	
	@GetMapping("/getCurrentBalanceAndIdempotencyKey/{username}")
	public CurrentBalanceAndIdempotencyKeyResponse getCurrentBalance(@PathVariable @Valid String username);
	
	@PutMapping("/currentBalance")
	public BigDecimal updateBalanceAfterTransaction(@RequestBody @Valid UpdateBalanceRequest balanceRequest);

}
