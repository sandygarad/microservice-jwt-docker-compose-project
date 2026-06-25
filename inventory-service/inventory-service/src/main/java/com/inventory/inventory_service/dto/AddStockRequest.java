package com.inventory.inventory_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AddStockRequest {

	@NotBlank(message = "SKU code must not be blank")
	private String skuCode;
	
	@NotNull(message = "Quantity must not be blank")
	@Positive(message = "Quantity must be greater than 0")
	private int quantity;
	
	public String getSkuCode() {
		return skuCode;
	}
	
	public int getQuantity() {
		return quantity;
	}
}
