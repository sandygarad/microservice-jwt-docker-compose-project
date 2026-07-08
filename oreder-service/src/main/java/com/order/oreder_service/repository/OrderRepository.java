package com.order.oreder_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.order.oreder_service.model.Orders;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {
	
	

}
