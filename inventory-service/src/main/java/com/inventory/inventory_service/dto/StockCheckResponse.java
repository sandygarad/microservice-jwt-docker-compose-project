package com.inventory.inventory_service.dto;

public class StockCheckResponse {
	
	private boolean isInStock;
	private String skuCode;
	private int requestedQuantity;
	private int availableQuantity;
	
	public StockCheckResponse() {
		
	}
	
	
	public StockCheckResponse(boolean isInStock, String skuCode, int requestedQuantity, int availableQuantity) {
		this.isInStock = isInStock;
		this.skuCode = skuCode;
		this.requestedQuantity = requestedQuantity;
		this.availableQuantity = availableQuantity;
	}



	public boolean isInStock() {
		return isInStock;
	}
	
	public String getSkuCode() {
		return skuCode;
	}
	
	public int getRequestedQuantity() {
		return requestedQuantity;
	}
	
	public int getAvailableQuantity() {
		return availableQuantity;
	}
	
}
