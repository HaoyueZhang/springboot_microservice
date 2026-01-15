package com.jayne.explore.sping.inventoryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListInventoryResponse {
    private List<InventoryResponse> inventoryResponseList;
}
