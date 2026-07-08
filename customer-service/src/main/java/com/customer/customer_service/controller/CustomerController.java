package com.customer.customer_service.controller;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.customer.customer_service.dto.CurrentBalanceAndIdempotencyKeyResponse;
import com.customer.customer_service.dto.RegisterRequest;
import com.customer.customer_service.dto.RegisterResponse;
import com.customer.customer_service.dto.UpdateBalanceRequest;
import com.customer.customer_service.dto.UpdateBalanceResponse;
import com.customer.customer_service.service.CustomerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@Validated
@RequestMapping("/ecomapi/customer")
public class CustomerController {
	
	private final CustomerService customerService;
	
	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<RegisterResponse> registerCustomer(@RequestBody @Valid RegisterRequest registerRequest){
		return new ResponseEntity<>(customerService.register(registerRequest), HttpStatus.CREATED);
	}
	
	@PutMapping("/udateBalance")
	public ResponseEntity<UpdateBalanceResponse> updateBalance(@RequestBody @Valid UpdateBalanceRequest updateRequest){
		return new ResponseEntity<>(customerService.updateBalance(updateRequest), HttpStatus.OK);
	}
	
	@GetMapping("/getCurrentBalanceAndIdempotencyKey/{username}")
	public ResponseEntity<CurrentBalanceAndIdempotencyKeyResponse> getCurrentBalance(@NotBlank @PathVariable String username){
		return new ResponseEntity<>(customerService.getCurrentBalance(username), HttpStatus.OK);
	}
	
	@PutMapping("/currentBalance")
	public ResponseEntity<BigDecimal> updateBalanceAfterTransaction(@RequestBody @Valid UpdateBalanceRequest balanceRequest){
		return new ResponseEntity<>(customerService.updateBalanceAfterTransaction(balanceRequest), HttpStatus.OK);
	}

}
