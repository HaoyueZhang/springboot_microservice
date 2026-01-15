package com.jayne.explore.sping.orderservice.mapper;

import com.jayne.explore.sping.orderservice.dto.request.CreateOrderRequest;
import com.jayne.explore.sping.orderservice.dto.request.UpdateOrderRequest;
import com.jayne.explore.sping.orderservice.dto.response.OrderResponse;
import com.jayne.explore.sping.orderservice.entity.Order;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponse toOrderResponse(Order order);

    List<OrderResponse> toOrderResponseList(List<Order> orderList);

    Order toEntity(CreateOrderRequest createOrderRequest);

    void updateEntity(@MappingTarget Order order, UpdateOrderRequest updateOrderRequest);
}
