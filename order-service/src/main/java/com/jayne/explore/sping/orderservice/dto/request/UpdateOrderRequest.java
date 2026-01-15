package com.jayne.explore.sping.orderservice.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateOrderRequest {

    @NotBlank(message="CustomerId is required.")
    private Long customerId;

    //private String orderNumber;

    @NotBlank(message="sku code is required.")
    private String sku;

    private double price;
    private Integer quantity;
}
