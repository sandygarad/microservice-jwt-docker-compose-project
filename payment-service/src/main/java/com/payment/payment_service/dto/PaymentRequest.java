package com.payment.payment_service.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PaymentRequest {

	@NotNull(message = "Amount is missing")
	@Positive
	private BigDecimal amount;

	@NotBlank(message = "Order Number is missing")
	private String orderNumber;

	@NotNull(message = "Quantity is missing")
	@Positive(message = "Quantity must be greater than zero")
	private Integer quantity;

	@NotNull(message = "Payment type is missing")
	private PaymentType paymentType;

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public PaymentType getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(PaymentType paymentType) {
		this.paymentType = paymentType;
	}

}
