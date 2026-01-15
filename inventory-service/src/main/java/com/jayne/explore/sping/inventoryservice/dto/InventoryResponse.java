package com.jayne.explore.sping.inventoryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryResponse {
    private Long id;
    private String sku;
    private Long quantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
