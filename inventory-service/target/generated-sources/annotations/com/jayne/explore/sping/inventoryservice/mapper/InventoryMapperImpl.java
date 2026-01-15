package com.jayne.explore.sping.inventoryservice.mapper;

import com.jayne.explore.sping.inventoryservice.dto.CreateInventoryRequest;
import com.jayne.explore.sping.inventoryservice.dto.InventoryResponse;
import com.jayne.explore.sping.inventoryservice.entity.Inventory;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-10T17:25:22-0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class InventoryMapperImpl implements InventoryMapper {

    @Override
    public Inventory toEntity(CreateInventoryRequest createInventoryRequest) {
        if ( createInventoryRequest == null ) {
            return null;
        }

        Inventory inventory = new Inventory();

        inventory.setSku( createInventoryRequest.getSku() );
        inventory.setQuantity( createInventoryRequest.getQuantity() );

        return inventory;
    }

    @Override
    public InventoryResponse toInventoryResponse(Inventory inventory) {
        if ( inventory == null ) {
            return null;
        }

        InventoryResponse.InventoryResponseBuilder inventoryResponse = InventoryResponse.builder();

        inventoryResponse.id( inventory.getId() );
        inventoryResponse.sku( inventory.getSku() );
        inventoryResponse.quantity( inventory.getQuantity() );
        inventoryResponse.createdAt( inventory.getCreatedAt() );
        inventoryResponse.updatedAt( inventory.getUpdatedAt() );

        return inventoryResponse.build();
    }

    @Override
    public List<InventoryResponse> toOrderResponseList(List<Inventory> inventoryList) {
        if ( inventoryList == null ) {
            return null;
        }

        List<InventoryResponse> list = new ArrayList<InventoryResponse>( inventoryList.size() );
        for ( Inventory inventory : inventoryList ) {
            list.add( toInventoryResponse( inventory ) );
        }

        return list;
    }
}
