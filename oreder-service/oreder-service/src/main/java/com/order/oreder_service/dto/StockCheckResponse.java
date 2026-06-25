package com.order.oreder_service.dto;

public class StockCheckResponse {
	
	private boolean inStock;
	private String skuCode;
	private int requestedQuantity;
	private int availableQuantity;
	
	public StockCheckResponse() {
		// TODO Auto-generated constructor stub
	}

	public StockCheckResponse(boolean inStock, String skuCode, int requestedQuantity, int availableQuantity) {
		super();
		this.inStock = inStock;
		this.skuCode = skuCode;
		this.requestedQuantity = requestedQuantity;
		this.availableQuantity = availableQuantity;
	}

	public boolean isInStock() {
		return inStock;
	}

	public void setInStock(boolean inStock) {
		this.inStock = inStock;
	}

	public String getSkuCode() {
		return skuCode;
	}

	public void setSkuCode(String skuCode) {
		this.skuCode = skuCode;
	}

	public int getRequestedQuantity() {
		return requestedQuantity;
	}

	public void setRequestedQuantity(int requestedQuantity) {
		this.requestedQuantity = requestedQuantity;
	}

	public int getAvailableQuantity() {
		return availableQuantity;
	}

	public void setAvailableQuantity(int availableQuantity) {
		this.availableQuantity = availableQuantity;
	}
	
	
}
