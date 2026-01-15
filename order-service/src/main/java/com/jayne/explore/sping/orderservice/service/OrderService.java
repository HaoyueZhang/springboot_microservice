package com.jayne.explore.sping.orderservice.service;

import com.jayne.explore.sping.orderservice.client.InventoryApiClient;
import com.jayne.explore.sping.orderservice.dto.request.CreateOrderRequest;
import com.jayne.explore.sping.orderservice.dto.response.OrderResponse;
import com.jayne.explore.sping.orderservice.entity.Order;
import com.jayne.explore.sping.orderservice.event.OrderPlacedEvent;
import com.jayne.explore.sping.orderservice.exception.OrderNotCreateException;
import com.jayne.explore.sping.orderservice.exception.OrderNotFoundException;
import com.jayne.explore.sping.orderservice.mapper.OrderMapper;
import com.jayne.explore.sping.orderservice.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class OrderService {

    @Value("${spring.kafka.template.default-topic}")
    private String orderPlacedTopic;

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final InventoryApiClient inventoryApiClient;
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    public OrderResponse createOrder(CreateOrderRequest createOrderRequest) {

        var isProductInStock = inventoryApiClient.isInSock(createOrderRequest.getSku()
                                                            , createOrderRequest.getQuantity());

        if(!isProductInStock) {
            throw new OrderNotCreateException("Order not create due to product {"
                                             + createOrderRequest.getSku() + "} is out of stack.");
        }

        Order order = orderMapper.toEntity(createOrderRequest);
        order.setOrderNumber(UUID.randomUUID().toString());
        order.setAmount(order.getPrice() * order.getQuantity());

        log.info("order: " + order);
        Order saved = orderRepository.save(order);
        OrderResponse orderResponse = orderMapper.toOrderResponse(saved);

        // send a message to kafka Topic:
        // create an Event
        OrderPlacedEvent orderPlacedEvent = new OrderPlacedEvent(order.getOrderNumber()
                ,createOrderRequest.getUserDetail().email()
                ,createOrderRequest.getUserDetail().firstName()
                ,createOrderRequest.getUserDetail().lastName());

        // push the event to a topic
        log.info("Start - sending orderPlacedEvent {} to Kafka topic {}", orderPlacedEvent, orderPlacedTopic);
        kafkaTemplate.send(orderPlacedTopic, orderPlacedEvent);
        log.info("end - sending orderPlacedEvent {} to Kafka topic {}", orderPlacedEvent, orderPlacedTopic);

        return orderResponse;
    }

    public OrderResponse getOrderById(long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));

        OrderResponse orderResponse = orderMapper.toOrderResponse(order);

        return orderResponse;
    }

    public Page<OrderResponse> getAllOrders(Pageable pageable) {

        Page<Order> orders = orderRepository.findAll(pageable);

        return orders.map(orderMapper::toOrderResponse);
    }
}
