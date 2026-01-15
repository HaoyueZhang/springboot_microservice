package com.jayne.explore.sping.orderservice.controller;

import com.jayne.explore.sping.orderservice.dto.request.CreateOrderRequest;
import com.jayne.explore.sping.orderservice.dto.response.OrderResponse;
import com.jayne.explore.sping.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id) {

        OrderResponse orderResponse = orderService.getOrderById(id);

        return ResponseEntity.ok(orderResponse);
    }

    @GetMapping
    public ResponseEntity<Page<OrderResponse>> getAllOrders(
            @RequestParam(defaultValue = "0") int page
            , @RequestParam(defaultValue = "20") int size
            , @RequestParam(defaultValue = "id, asc") String[] sort) {

        // parse sort parameters
        Sort.Direction direction = sort[1].equalsIgnoreCase("desc")
                ? Sort.Direction.DESC:Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort[0]));
        Page<OrderResponse> orderResponsePage = orderService.getAllOrders(pageable);

        return ResponseEntity.ok(orderResponsePage);
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody CreateOrderRequest createOrderRequest) {

        OrderResponse orderResponse = orderService.createOrder(createOrderRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(orderResponse);
    }
}
