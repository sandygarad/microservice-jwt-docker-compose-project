package com.payment.payment_service.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.payment.payment_service.dto.CurrentBalanceAndIdempotencyKeyResponse;
import com.payment.payment_service.dto.OrderDetails;
import com.payment.payment_service.dto.PaymentRequest;
import com.payment.payment_service.dto.PaymentResoponse;
import com.payment.payment_service.dto.PaymentStatus;
import com.payment.payment_service.dto.UpdateBalanceRequest;
import com.payment.payment_service.exception.CustomerDetailsNotFoundException;
import com.payment.payment_service.exception.CustomerServiceException;
import com.payment.payment_service.exception.DuplicateOrderException;
import com.payment.payment_service.exception.IdempotencyKeyExistsException;
import com.payment.payment_service.exception.InsufficientFundException;
import com.payment.payment_service.exception.OrderNotFoundException;
import com.payment.payment_service.exception.OrderServiceException;
import com.payment.payment_service.feign.CustomerServiceClient;
import com.payment.payment_service.feign.OrderFeignClient;
import com.payment.payment_service.model.Payment;
import com.payment.payment_service.repository.PaymentRepository;

import feign.FeignException;

@Service
public class PaymentService {

	private final PaymentRepository paymentRepository;
	private final OrderFeignClient orderFeignClient;
	private final CustomerServiceClient customerServiceClient;
	// private final WalletService service;

	private final Logger log = LoggerFactory.getLogger(PaymentService.class);

	public PaymentService(PaymentRepository paymentRepository, OrderFeignClient orderFeignClient,
			CustomerServiceClient customerServiceClient) {
		this.paymentRepository = paymentRepository;
		this.orderFeignClient = orderFeignClient;
		this.customerServiceClient = customerServiceClient;
	}

	@Transactional
	public PaymentResoponse createPayment(PaymentRequest request, String username, String idempotencyKey) {

		log.info("Starting payment processing. OrderNumber={}, UserId={}", request.getOrderNumber(), username);

		if (paymentRepository.existsByOrderNumber(request.getOrderNumber())) {
			throw new DuplicateOrderException("Order already exists");
		}
		// boolean success = true;
		Optional<Payment> existingPayment = paymentRepository.findByIdempotencyKey(idempotencyKey);

		if (existingPayment.isPresent()) {
			log.info("Duplicate payment request detected. Returning existing payment. OrderNumber={}",
					request.getOrderNumber());
			Payment payment = existingPayment.get();

			return new PaymentResoponse(payment.getPaymentStatus(), payment.getOrderNumber());
		}
		if (paymentRepository.existsByOrderNumber(request.getOrderNumber())) {
			throw new DuplicateOrderException("Order already paid");
		}

		CurrentBalanceAndIdempotencyKeyResponse customer = getPaymentDetails(username);

		validateIdempotencyKey(customer.getIdempotencyKey(), idempotencyKey);

		validateOrder(request.getOrderNumber());

		BigDecimal totalAmount = calculateTotalAmount(request);

		validateSufficientBalance(customer.getCurrentBalance(), totalAmount);

		Payment payment = buildPayment(request, username, idempotencyKey, totalAmount);

		BigDecimal currentBalance = deductCustomerBalance(username, totalAmount);

		payment.setPaymentStatus(PaymentStatus.SUCCESS);

		try {
			paymentRepository.save(payment);
		} catch (DataIntegrityViolationException ex) {
			throw new DuplicateOrderException("Payment already processed");
		}

		log.info("Payment successful. user={}, order={}, remainingBalance={}", username, request.getOrderNumber(),
				currentBalance);

		return new PaymentResoponse(PaymentStatus.SUCCESS, request.getOrderNumber());
	}

	private BigDecimal calculateTotalAmount(PaymentRequest request) {

		return request.getAmount().multiply(BigDecimal.valueOf(request.getQuantity()));
	}

	private Payment buildPayment(PaymentRequest request, String username, String idempotencyKey,
			BigDecimal totalAmount) {

		Payment payment = new Payment();

		payment.setOrderNumber(request.getOrderNumber());
		payment.setAmount(totalAmount);
		payment.setPaymentStatus(PaymentStatus.INITIATED);
		payment.setUserName(username);
		payment.setIdempotencyKey(idempotencyKey);

		return payment;
	}

	private void validateSufficientBalance(BigDecimal currentBalance, BigDecimal totalAmount) {

		if (currentBalance.compareTo(totalAmount) < 0) {
			throw new InsufficientFundException("Insufficient balance");
		}
	}

	private void validateIdempotencyKey(String dbKey, String requestKey) {

		if (!dbKey.equals(requestKey)) {
			throw new IdempotencyKeyExistsException("Invalid Idempotency-Key");
		}
	}

	private void validateOrder(String orderNumber) {

		log.info("Validating order {}", orderNumber);

		try {

			OrderDetails order = orderFeignClient.getOrderDetails(orderNumber);

			if (order == null || order.getOrderNumber() == null) {
				throw new OrderNotFoundException("Order not found for order number " + orderNumber);
			}

		} catch (FeignException ex) {

			log.error("Order service failed", ex);

			throw new OrderServiceException("Unable to communicate with Order Service");
		}
	}

	public CurrentBalanceAndIdempotencyKeyResponse getPaymentDetails(String username) {

		try {

			CurrentBalanceAndIdempotencyKeyResponse response = customerServiceClient.getCurrentBalance(username);

			if (response == null) {
				throw new CustomerDetailsNotFoundException("Customer not found");
			}

			return response;

		} catch (FeignException ex) {

			log.error("Customer service failed", ex);

			throw new CustomerServiceException("Unable to communicate with Customer Service");
		}
	}

	private BigDecimal deductCustomerBalance(String username, BigDecimal amount) {

		UpdateBalanceRequest request = new UpdateBalanceRequest();
		request.setUsername(username);
		request.setBalance(amount);

		try {

			return customerServiceClient.updateBalanceAfterTransaction(request);

		} catch (FeignException ex) {

			log.error("Balance deduction failed", ex);

			throw new CustomerServiceException("Unable to update customer balance");
		}
	}
}
