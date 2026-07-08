package com.customer.customer_service.dto;

import java.math.BigDecimal;

public class CurrentBalanceAndIdempotencyKeyDto {

	private BigDecimal currentBalance;
	private String idempotencyKey;
	
	public CurrentBalanceAndIdempotencyKeyDto() {
		
	}

	public CurrentBalanceAndIdempotencyKeyDto(BigDecimal currentBalance, String idempotencyKey) {
		super();
		this.currentBalance = currentBalance;
		this.idempotencyKey = idempotencyKey;
	}

	public BigDecimal getCurrentBalance() {
		return currentBalance;
	}

	public String getIdempotencyKey() {
		return idempotencyKey;
	}

}
