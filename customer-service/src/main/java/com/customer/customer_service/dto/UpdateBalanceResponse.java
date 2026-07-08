package com.customer.customer_service.dto;

import java.math.BigDecimal;

public class UpdateBalanceResponse {

	private String username;
	private BigDecimal currentBalance;

	public UpdateBalanceResponse() {

	}

	public UpdateBalanceResponse(String username, BigDecimal currentBalance) {
		super();
		this.username = username;
		this.currentBalance = currentBalance;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public BigDecimal getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(BigDecimal currentBalance) {
		this.currentBalance = currentBalance;
	}

}
