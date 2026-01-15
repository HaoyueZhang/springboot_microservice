package com.jayne.explore.sping.orderservice.mapper;

import com.jayne.explore.sping.orderservice.dto.request.CreateOrderRequest;
import com.jayne.explore.sping.orderservice.dto.request.UpdateOrderRequest;
import com.jayne.explore.sping.orderservice.dto.response.OrderResponse;
import com.jayne.explore.sping.orderservice.entity.Order;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-01-10T17:23:06-0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class OrderMapperImpl implements OrderMapper {

    @Override
    public OrderResponse toOrderResponse(Order order) {
        if ( order == null ) {
            return null;
        }

        OrderResponse.OrderResponseBuilder orderResponse = OrderResponse.builder();

        orderResponse.id( order.getId() );
        if ( order.getCustomerId() != null ) {
            orderResponse.customerId( String.valueOf( order.getCustomerId() ) );
        }
        orderResponse.orderNumber( order.getOrderNumber() );
        orderResponse.sku( order.getSku() );
        orderResponse.quantity( order.getQuantity() );
        orderResponse.price( order.getPrice() );
        orderResponse.amount( order.getAmount() );
        orderResponse.createdAt( order.getCreatedAt() );
        orderResponse.updatedAt( order.getUpdatedAt() );

        return orderResponse.build();
    }

    @Override
    public List<OrderResponse> toOrderResponseList(List<Order> orderList) {
        if ( orderList == null ) {
            return null;
        }

        List<OrderResponse> list = new ArrayList<OrderResponse>( orderList.size() );
        for ( Order order : orderList ) {
            list.add( toOrderResponse( order ) );
        }

        return list;
    }

    @Override
    public Order toEntity(CreateOrderRequest createOrderRequest) {
        if ( createOrderRequest == null ) {
            return null;
        }

        Order.OrderBuilder order = Order.builder();

        order.customerId( createOrderRequest.getCustomerId() );
        order.sku( createOrderRequest.getSku() );
        order.price( createOrderRequest.getPrice() );
        order.quantity( (int) createOrderRequest.getQuantity() );

        return order.build();
    }

    @Override
    public void updateEntity(Order order, UpdateOrderRequest updateOrderRequest) {
        if ( updateOrderRequest == null ) {
            return;
        }

        order.setCustomerId( updateOrderRequest.getCustomerId() );
        order.setSku( updateOrderRequest.getSku() );
        order.setPrice( updateOrderRequest.getPrice() );
        order.setQuantity( updateOrderRequest.getQuantity() );
    }
}
