package com.jayne.explore.sping.inventoryservice.service;

import com.jayne.explore.sping.inventoryservice.dto.CreateInventoryRequest;
import com.jayne.explore.sping.inventoryservice.dto.InventoryResponse;
import com.jayne.explore.sping.inventoryservice.dto.ListInventoryResponse;
import com.jayne.explore.sping.inventoryservice.entity.Inventory;
import com.jayne.explore.sping.inventoryservice.mapper.InventoryMapper;
import com.jayne.explore.sping.inventoryservice.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;

    public InventoryResponse createInventory(CreateInventoryRequest createInventoryRequest) {
        Inventory inventory = inventoryMapper.toEntity(createInventoryRequest);

        Inventory savedInventory = inventoryRepository.save(inventory);

        return inventoryMapper.toInventoryResponse(savedInventory);
    }

    public Page<InventoryResponse> getAllInventories(Pageable pageable) {

        Page<Inventory> inventories = inventoryRepository.findAll(pageable);

        return inventories.map(inventoryMapper::toInventoryResponse);
    }

    /*public ListInventoryResponse getAllInventory() {
        List<Inventory> inventoryList = inventoryRepository.findAll();

        ListInventoryResponse listInventoryResponse = inventoryMapper.toOrderResponseList(inventoryList);
        return listInventoryResponse;
    }*/

    public boolean isInstock(String sku, Long quantity) {
        return inventoryRepository
                .existsBySkuAndQuantityIsGreaterThanEqual(sku, quantity);
    }
}
