package com.jayne.explore.sping.inventoryservice.repository;

import com.jayne.explore.sping.inventoryservice.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    boolean existsBySkuAndQuantityIsGreaterThanEqual(String sku, Long quantity);
}
