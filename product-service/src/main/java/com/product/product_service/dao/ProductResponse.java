package com.product.product_service.dao;

import java.math.BigDecimal;

public class ProductResponse {
	
	private final int id;
	private final String name;
	private final String description;
	private final String skuCode;
	private final BigDecimal price;
	
	public ProductResponse(int id, String name, String description, String skuCode, BigDecimal price) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.skuCode = skuCode;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public String getDescription() {
		return description;
	}
	
	public String getSkuCode() {
		return skuCode;
	}
	
	public BigDecimal getPrice() {
		return price;
	}
}
