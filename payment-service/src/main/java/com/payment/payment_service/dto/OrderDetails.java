package com.payment.payment_service.dto;

public class OrderDetails {
	
	private String orderNumber;
	private OrderStatus orderStatus;
	
	public OrderDetails() {
		
	}

	public OrderDetails(String orderNumber, OrderStatus orderStatus) {
		super();
		this.orderNumber = orderNumber;
		this.orderStatus = orderStatus;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

}
