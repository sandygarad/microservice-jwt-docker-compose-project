package com.order.oreder_service.dto;

public class OrderResponse {
	
	private final String orderStatus;
	private final String orderNumber;
	public OrderResponse(String orderStatus, String orderNumber) {
		super();
		this.orderStatus = orderStatus;
		this.orderNumber = orderNumber;
	}
	
	public String getOrderStauts() {
		return orderStatus;
	}
	
	public String getOrderNumber() {
		return orderNumber;
	}

}
