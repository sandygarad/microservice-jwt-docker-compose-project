package com.customer.customer_service.dto;

import java.math.BigDecimal;

public class CurrentBalanceAndIdempotencyKeyResponse {

	private BigDecimal currentBalance;
	private String idempotencyKey;

	public CurrentBalanceAndIdempotencyKeyResponse() {

	}

	public CurrentBalanceAndIdempotencyKeyResponse(BigDecimal currentBalance, String idempotencyKey) {
		super();
		this.currentBalance = currentBalance;
		this.idempotencyKey = idempotencyKey;
	}

	public BigDecimal getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(BigDecimal currentBalance) {
		this.currentBalance = currentBalance;
	}

	public String getIdempotencyKey() {
		return idempotencyKey;
	}

	public void setIdempotencyKey(String idempotencyKey) {
		this.idempotencyKey = idempotencyKey;
	}

}
