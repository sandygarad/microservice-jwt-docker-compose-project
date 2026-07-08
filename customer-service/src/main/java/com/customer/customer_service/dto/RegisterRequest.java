package com.customer.customer_service.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RegisterRequest {

	@NotBlank(message = "IdempotencyKey is missing")
	private String idempotencyKey;
	
	@NotNull(message = "Initial balance is missing")
	@Positive(message = "Intial Balance must be positive and greater that 0")
	private BigDecimal initialBalance;
	
	@NotBlank(message = "UserName is missing")
	private String username;

	public String getIdempotencyKey() {
		return idempotencyKey;
	}

	public void setIdempotencyKey(String idempotencyKey) {
		this.idempotencyKey = idempotencyKey;
	}

	public BigDecimal getInitialBalance() {
		return initialBalance;
	}

	public void setInitialBalance(BigDecimal initialBalance) {
		this.initialBalance = initialBalance;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

}
