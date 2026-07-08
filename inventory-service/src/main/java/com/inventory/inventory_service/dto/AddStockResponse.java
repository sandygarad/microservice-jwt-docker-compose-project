package com.inventory.inventory_service.dto;

public class AddStockResponse {
	
	private final String stockAddRespons;
	private final String skuCode;
	private final int stock;
	public AddStockResponse(String stockAddRespons, String skuCode, int stock) {
		super();
		this.stockAddRespons = stockAddRespons;
		this.skuCode = skuCode;
		this.stock = stock;
	}
	
	public String getStockAddRespons() {
		return stockAddRespons;
	}
	
	public String getSkuCode() {
		return skuCode;
	}
	
	public int getStock() {
		return stock;
	}

}
