package com.product.product_service.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.product.product_service.dao.ApiResponse;
import com.product.product_service.dao.ProductRequest;
import com.product.product_service.dao.ProductResponse;
import com.product.product_service.service.ProductService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@Validated
@RequestMapping("/ecomapi/products")
public class ProductController {
	
	private final ProductService service;
	
	public ProductController(ProductService service) {
		this.service = service;
	}
	
	@PostMapping("/create")
	@ResponseStatus(HttpStatus.CREATED)
	public ProductResponse createProduct(@Valid @RequestBody ProductRequest request) {
		return service.createProduct(request);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProductResponse> getProductByProductId(@PathVariable @Positive int id){
		
			ProductResponse response = service.getProductByProductId(id);
			return ResponseEntity.ok(response);
	}
	
	@GetMapping("/exists/sku/{skuCode}")
	public ResponseEntity<Map<String, Boolean>> isProductExists(@PathVariable String skuCode) {
		boolean exists = service.isProductExists(skuCode);
		return ResponseEntity.ok(Collections.singletonMap("exists", exists));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteProductByProductId(@PathVariable @Positive int id){
			service.deleteProductByProductId(id);
			return ResponseEntity.ok(new ApiResponse(true, "Product Deleted successfully"));
	}
	
	@GetMapping("/allProducts")
	//@ResponseStatus(HttpStatus.OK)
	public ResponseEntity<?> getAllProducts(){
		List<ProductResponse> products = service.getAllProducts(); 
		return ResponseEntity.ok(products);
	}

}
