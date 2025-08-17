package com.cshop.inventory_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cshop.inventory_service.model.Inventory;

@Repository
public interface InventoryRepo extends JpaRepository<Inventory, String> {

    List<Inventory> findBySkuCodeIn(List<String> skuCodes);
    
    Optional<Inventory> findBySkuCode(String skuCode);
}
