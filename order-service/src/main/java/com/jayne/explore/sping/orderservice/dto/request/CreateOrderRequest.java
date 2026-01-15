package com.jayne.explore.sping.orderservice.dto.request;

import com.jayne.explore.sping.orderservice.dto.UserDetail;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class CreateOrderRequest {

    @NotBlank(message="CustomerId is required.")
    private Long customerId;

    @NotBlank(message="sku code is required.")
    private String sku;

    private UserDetail userDetail;

    private double price;

    private long quantity;

}
