package com.customer.customer_service.service;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.customer.customer_service.dto.CurrentBalanceAndIdempotencyKeyDto;
import com.customer.customer_service.dto.CurrentBalanceAndIdempotencyKeyResponse;
import com.customer.customer_service.dto.RegisterRequest;
import com.customer.customer_service.dto.RegisterResponse;
import com.customer.customer_service.dto.UpdateBalanceRequest;
import com.customer.customer_service.dto.UpdateBalanceResponse;
import com.customer.customer_service.exception.CustomerNotFoundException;
import com.customer.customer_service.exception.InsufficientFundException;
import com.customer.customer_service.exception.UserAlReadyExistException;
import com.customer.customer_service.model.CustomerDetails;
import com.customer.customer_service.repository.CustomerRepository;

import jakarta.validation.Valid;

@Service
public class CustomerService {

	private final CustomerRepository customerRepository;

	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	Logger log = LoggerFactory.getLogger(CustomerService.class);

	public RegisterResponse register(RegisterRequest registerRequest) {
		log.info("Processing Register customer request...");
		CustomerDetails customerDetails = new CustomerDetails();

		log.info("Checking if user exist in db with username= {}", registerRequest.getUsername());

		customerRepository.findByUsername(registerRequest.getUsername())
				.ifPresent(customer -> {
				throw new UserAlReadyExistException(
						"User already present in db with username " + registerRequest.getUsername());
		});
		customerDetails.setUsername(registerRequest.getUsername());
		customerDetails.setIdempotencyKey(registerRequest.getIdempotencyKey());
		customerDetails.setInitialBalance(registerRequest.getInitialBalance());
		customerDetails.setCurrentBalance(registerRequest.getInitialBalance());
		customerRepository.save(customerDetails);
		log.info("Customer registered successfully with userId= {} ", customerDetails.getUserId());
		return new RegisterResponse(customerDetails.getUserId(), customerDetails.getUsername());

	}

	public UpdateBalanceResponse updateBalance(UpdateBalanceRequest updateRequest) {

		log.info("Received request to update balance for username= {}", updateRequest.getUsername());

		log.info("Checking if record is present in db for given username= {}", updateRequest.getUsername());

		CustomerDetails existsCustomerDetails = customerRepository.findByUsername(updateRequest.getUsername()).get();
		if (existsCustomerDetails == null) {
			log.error("Customer not found with username = {}", updateRequest.getUsername());
			throw new CustomerNotFoundException("Customer not found with username " + updateRequest.getUsername());
		}
		existsCustomerDetails.setCurrentBalance(existsCustomerDetails.getCurrentBalance().add(updateRequest.getBalance()));
		log.info("Saving record to database...");
		customerRepository.save(existsCustomerDetails);
		log.info("Record updated and saved in database successfully for username = {}", updateRequest.getUsername());
		return new UpdateBalanceResponse(updateRequest.getUsername(), existsCustomerDetails.getCurrentBalance());

	}

	public CurrentBalanceAndIdempotencyKeyResponse getCurrentBalance(String username) {
		log.info("Fetching currentBalance and idempotency key for username = {}", username);
		CustomerDetails customerDetails = customerRepository
				.findByUsername(username)
				.orElseThrow(() -> new CustomerNotFoundException(
						"Unable to fetch as record not found for username " + username));
		
		return new CurrentBalanceAndIdempotencyKeyResponse(customerDetails.getCurrentBalance(),
				customerDetails.getIdempotencyKey());
	}

	public BigDecimal updateBalanceAfterTransaction(@Valid UpdateBalanceRequest balanceRequest) {
		log.info("Requested to update the current balance for username= {}", balanceRequest.getUsername());
		log.info("Fetching current balance record for username= {}", balanceRequest.getUsername());
		CustomerDetails updatedBalance = customerRepository.findByUsername(balanceRequest.getUsername())
									.orElseThrow(() -> new CustomerNotFoundException("Record not found for username " + balanceRequest.getUsername()));
		if(updatedBalance.getCurrentBalance().compareTo(BigDecimal.ZERO) <= 0 || updatedBalance.getCurrentBalance().compareTo(balanceRequest.getBalance()) < 0) {
			throw new InsufficientFundException("Fund is not available, please add fund and try again later");
		}
		BigDecimal saveCurrentBalance = updatedBalance.getCurrentBalance() .subtract(balanceRequest.getBalance());
		CustomerDetails existsCustomerDetails = customerRepository.findByUsername(balanceRequest.getUsername()).get();
		if (existsCustomerDetails == null) {
			log.error("Customer not found with username = {}", balanceRequest.getUsername());
			throw new CustomerNotFoundException("Customer not found with username " + balanceRequest.getUsername());
		}
		
		existsCustomerDetails.setCurrentBalance(saveCurrentBalance);
		customerRepository.save(existsCustomerDetails);
		return saveCurrentBalance;
	}

}
