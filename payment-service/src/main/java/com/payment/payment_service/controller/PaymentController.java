package com.payment.payment_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payment.payment_service.dto.PaymentRequest;
import com.payment.payment_service.dto.PaymentResoponse;
import com.payment.payment_service.service.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/ecomapi/payment")
public class PaymentController {
	
	private final PaymentService paymentService;
	
	public PaymentController(PaymentService paymentService) {
		this.paymentService = paymentService;
	}
	
	@PostMapping("/payments")
	public ResponseEntity<PaymentResoponse> makePayment(@RequestBody @Valid PaymentRequest paymentRequest, 
			@RequestHeader("X-User-Username") String username, @RequestHeader("Idempotency-Key") String idempotencyKey ){
		return ResponseEntity.ok(paymentService.createPayment(paymentRequest, username, idempotencyKey));
	}

}
