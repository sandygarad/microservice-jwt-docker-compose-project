package com.inventory.inventory_service.service;

import java.time.LocalDateTime;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.inventory.inventory_service.dto.AddStockRequest;
import com.inventory.inventory_service.dto.StockCheckResponse;

import com.inventory.inventory_service.exception.InventoryServiceException;
import com.inventory.inventory_service.exception.ProductNotFoundException;
import com.inventory.inventory_service.feignclient.ProductServiceClient;
import com.inventory.inventory_service.model.Inventory;
import com.inventory.inventory_service.repository.InventoryRepo;

@Service
public class InventoryService {
	
	private final InventoryRepo repo;
	private final ProductServiceClient client;
	
	public InventoryService(InventoryRepo repo, ProductServiceClient client) {
		this.repo = repo;
		this.client = client;
	}
	
	Logger log = LoggerFactory.getLogger(InventoryService.class);
	
	public StockCheckResponse checkStockAvailability(String skuCode, int quantity) {
		
		log.info("Start ---- checking stock for SKU: {}, requested quantity: {}",skuCode,quantity);
		
			Inventory inventory = repo.findBySkuCode(skuCode)
										.orElseThrow(() -> {
											log.error("Product not found in inventory with SKU: {}", skuCode);
											return new ProductNotFoundException("Currently Product is out of stock in inventory, please try again later");

										}) ;
			int availableQuantity = inventory.getQuantity();
			boolean isInStock = availableQuantity >= quantity;
			log.info("End -- SKU: {}, Requested quantity: {}, In stock: {}", skuCode, quantity, isInStock);
			return new StockCheckResponse(isInStock, skuCode, quantity, availableQuantity);
	}
	
	public void addStock(AddStockRequest addStockRequest) {
		
		String skuCode = addStockRequest.getSkuCode();
		int quantity = addStockRequest.getQuantity();
		
		log.info("Start--------Checking if product exists or not");
		Map<String, Boolean> isExists;
		try {
			log.info("Calling Product-service---------", skuCode);
			isExists = client.isProductExists(skuCode).getBody();
			Boolean exists = isExists.get("exists");
			log.info("Called Product-serice---------", isExists.get(exists));
			if(Boolean.FALSE.equals(exists)) {
					log.error("Product with SKU: {} not present in inventory ", addStockRequest.getSkuCode());
					throw new InventoryServiceException("Product does not found with SKU: " + skuCode);
				
			}
		
		
		log.info("END----------Product checking done");
		log.info("Adding stock for SKU: {}, Quantity: {}", skuCode, quantity);
		
		
			Inventory existingItem = repo.findBySkuCode(skuCode).orElseGet(() -> {
											Inventory inventory = new Inventory();
											inventory.setQuantity(quantity);
											inventory.setSkuCode(skuCode);
											return inventory;
			});
			
			existingItem.setQuantity(existingItem.getQuantity() + quantity);
			existingItem.setLastUpdated(LocalDateTime.now());
			repo.save(existingItem);
			log.info("Stock added for SKU: {}, New quantity: {}", skuCode, existingItem.getQuantity());
		}catch(InventoryServiceException ex) {
			throw ex;
		}catch(Exception ex) {
			log.error("Unexcepted error occurs while adding SKU: {}", skuCode);
			throw new InventoryServiceException("Failed to add stock in inventory with SKU: " + skuCode, ex);
		}
	}

}
