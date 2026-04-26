package com.programming.techie.inventoryservice.repository;

import com.programming.techie.inventoryservice.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    // Custom method to find stock by SKU
    // SQL Generated: SELECT * FROM t_inventory WHERE sku_code = ?
    Optional<Inventory> findBySkuCode(String skuCode);
}