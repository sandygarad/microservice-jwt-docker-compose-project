package com.product.product_service.dao;

import java.math.BigDecimal;

import jakarta.annotation.Nonnull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProductRequest {
	
	@NotBlank(message = "Product name is required")
	private String name;
	
	@NotBlank(message = "Product description is required")
	private String description;
	
	@NotBlank(message = "SKU code is required")
	private String skuCode;
	
	@NotNull(message = "Price is required")
	@Positive(message = "Product price must be greater than 0")
	private BigDecimal price;
	
	public ProductRequest() {}
	
	public ProductRequest(String name, String description, String skuCode, BigDecimal price) {
		super();
		this.name = name;
		this.description = description;
		this.skuCode = skuCode;
		this.price = price;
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
