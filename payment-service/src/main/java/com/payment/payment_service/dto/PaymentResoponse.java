package com.payment.payment_service.dto;

public class PaymentResoponse {

	private PaymentStatus paymentStatus;
	private String orderNumber;

	public PaymentResoponse(PaymentStatus paymentStatus, String orderNumber) {
		super();
		this.paymentStatus = paymentStatus;
		this.orderNumber = orderNumber;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public PaymentStatus getPaymentStatus() {
		return paymentStatus;
	}

}
