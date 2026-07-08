package com.customer.customer_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.customer.customer_service.model.CustomerDetails;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerDetails, Long> {

	@Query("select c from CustomerDetails c where c.username = :username")
	Optional<CustomerDetails> findByUsername(@Param("username") String username);

	/*
	 * @Query(""" SELECT new
	 * com.customer.customer_service.dto.CurrentBalanceAndIdempotencyKeyDto(
	 * c.currentBalance, c.idempotancyKey) FROM CustomerDetails c WHERE c.username =
	 * :username """) Optional<CurrentBalanceAndIdempotencyKeyDto>
	 * findCurrentBalanceAndIdempotencyKeyByUsername(
	 * 
	 * @Param("username") String username);
	 */


}
