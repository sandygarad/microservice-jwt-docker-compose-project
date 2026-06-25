package com.inventory.inventory_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.inventory_service.dto.AddStockRequest;
import com.inventory.inventory_service.dto.AddStockResponse;
import com.inventory.inventory_service.dto.StockCheckResponse;
import com.inventory.inventory_service.service.InventoryService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@RestController
@Validated
@RequestMapping("/ecomapi/inventory")
public class InventoryCntroller {
	
	private final InventoryService inventoryService;
	
	public InventoryCntroller(InventoryService inventoryService) {
		this.inventoryService = inventoryService;
	}
	
	@GetMapping("/check")
	public ResponseEntity<StockCheckResponse>  isInStock(@RequestParam @NotBlank String skuCode, @RequestParam @Positive int quantity){
		StockCheckResponse checkResponse = inventoryService.checkStockAvailability(skuCode, quantity);
		return ResponseEntity.ok(checkResponse);
	}
	
	@PostMapping("/add-stock")
	public ResponseEntity<AddStockResponse> addStock(@Valid @RequestBody AddStockRequest addStockRequest){
		inventoryService.addStock(addStockRequest);
		AddStockResponse response = new AddStockResponse("Stock added successfully in inventory", addStockRequest.getSkuCode(), addStockRequest.getQuantity());
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

}
