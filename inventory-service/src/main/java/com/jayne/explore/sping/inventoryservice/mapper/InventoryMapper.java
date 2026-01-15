package com.jayne.explore.sping.inventoryservice.mapper;

import com.jayne.explore.sping.inventoryservice.dto.CreateInventoryRequest;
import com.jayne.explore.sping.inventoryservice.dto.InventoryResponse;
import com.jayne.explore.sping.inventoryservice.entity.Inventory;

import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel="spring")
public interface InventoryMapper {

    Inventory toEntity(CreateInventoryRequest createInventoryRequest);

    InventoryResponse toInventoryResponse(Inventory inventory);

    List<InventoryResponse> toOrderResponseList(List<Inventory> inventoryList);
}

