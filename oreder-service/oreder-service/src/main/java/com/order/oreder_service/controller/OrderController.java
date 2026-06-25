package com.order.oreder_service.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.order.oreder_service.dto.OrderRequest;
import com.order.oreder_service.dto.OrderResponse;
import com.order.oreder_service.service.OrderService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/ecomapi/order")
@Slf4j
public class OrderController {
	
	@Autowired
	OrderService orderService;
	Logger log = LoggerFactory.getLogger(OrderController.class);
	
	@PostMapping("/placeOrder")
	public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest orderRequest, @RequestHeader("loggedInUser") String username, @RequestHeader("loggedInEmail") String email) {
		String orderNumber = orderService.placeOrder(orderRequest, username, email);
		log.info("Order placed successfully with orderNumber {}", orderNumber);
		return ResponseEntity.status(HttpStatus.OK).body(new OrderResponse("Order placed successfully", orderNumber));
		}
}
