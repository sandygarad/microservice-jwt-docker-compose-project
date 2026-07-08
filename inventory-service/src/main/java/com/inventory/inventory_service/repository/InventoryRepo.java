package com.inventory.inventory_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inventory.inventory_service.model.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, Integer> {
	
	@Query("SELECT CASE WHEN COUNT(i) > 0 THEN TRUE ELSE FALSE END " + 
	 " FROM Inventory i WHERE i.skuCode = :skuCode AND i.quantity >= :quantity")
	boolean existAndQuantityGreaterThanOne(@Param("skuCode") String skuCode, @Param("quantity") int quantity);
	
	@Query("SELECT i FROM Inventory i WHERE i.skuCode = :skuCode")
	Optional<Inventory> findBySkuCode(@Param("skuCode") String skuCode);

}
