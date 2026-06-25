package com.order.oreder_service.service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.order.oreder_service.dto.OrderRequest;
import com.order.oreder_service.dto.StockCheckResponse;
import com.order.oreder_service.event.OrderPlacingEvent;
import com.order.oreder_service.exception.FeignClientException;
import com.order.oreder_service.exception.InsufficientInventoryException;
import com.order.oreder_service.exception.InventoryServiceException;
import com.order.oreder_service.exception.ProductNotFoundException;
import com.order.oreder_service.feignClient.InventoryClient;
import com.order.oreder_service.model.Orders;
import com.order.oreder_service.repository.OrderRepository;

import feign.RetryableException;
import jakarta.transaction.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private InventoryClient client;
	//private final KafkaTemplate<String, Object> kafkaTemplate;
	
	public OrderService(
			OrderRepository orderRepository, InventoryClient client) {
		//this.kafkaTemplate = kafkaTemplate;
		this.orderRepository = orderRepository;
		this.client = client;
	}
	
	Logger log = LoggerFactory.getLogger(OrderService.class);
	
	@Transactional
	public String placeOrder(OrderRequest orderRequest, String username, String email) {
		StockCheckResponse isInStock;
		
			log.info("User {} ordered {} ", username, orderRequest.getSkuCode());
			
			log.info("Checking if product is available in inventory");
				log.info("Calling inventory-service-----------");
				try {
				isInStock = client.isInStock(orderRequest.getSkuCode(), orderRequest.getQuantity()).getBody();
				}catch(RetryableException ex) {
					throw new InventoryServiceException("Inventory service is unavailable");
				}
				log.info("Inventory service called-----------------");
				log.info("isInStock------------{}", isInStock);
			
			
			if(isInStock == null) {
				throw new FeignClientException("Empty response from inventory service");
			}
			if(!isInStock.isInStock()) {
				Boolean i = isInStock.isInStock();
				log.info("I------------{}", i);
				log.error("Available quantity {} is less than orderd quantity {}", isInStock.getAvailableQuantity(), orderRequest.getQuantity());
				throw new InsufficientInventoryException(String.format("Insufficient stock in inventory, Available quantity %d is less than ordered quantity %d", isInStock.getAvailableQuantity(), orderRequest.getQuantity()));
			}
			
			 log.info("Creating new order"); Orders orders = new Orders();
			 orders.setOrederNumber(UUID.randomUUID().toString());
			 orders.setPrice(orderRequest.getPrice().multiply(BigDecimal.valueOf(
			 orderRequest.getQuantity()))); orders.setSkuCode(orderRequest.getSkuCode());
			 orders.setQuantity(orderRequest.getQuantity());
			 orders.setOrderOwner(username);
			  
			 Orders saveOrder = orderRepository.save(orders);
			 log.info("Order placed successfully with orderNumber {} and OrderId {} ",
			 orders.getOrederNumber(),saveOrder.getId());
			  
			 
			 log.info("Sending message to Kafka Topic to trigger order placed mail to user");
			 OrderPlacingEvent event = new OrderPlacingEvent(); event.setEmail(email);
			 event.setOrderNumber(saveOrder.getOrederNumber());
			 log.info("Start - Sending OrderPlacedEvent {} to Kafka topic order-placing",event); //kafkaTemplate.send("order-placing", event);
			 log.info("End - Sending OrderPlacedEvent {} to Kafka topic order-placing",event); return saveOrder.getOrederNumber(); 
	}

}
