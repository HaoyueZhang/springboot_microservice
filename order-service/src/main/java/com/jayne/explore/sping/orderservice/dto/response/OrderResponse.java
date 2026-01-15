package com.jayne.explore.sping.orderservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private String customerId;                // use customer's email as customerId
    private String orderNumber;
    private String sku;
    private Integer quantity;
    private Double price;
    private Double amount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
