package com.devops.ordermanagement.controller;

import com.devops.ordermanagement.dto.request.OrderRequestDTO;
import com.devops.ordermanagement.entity.Order;
import com.devops.ordermanagement.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody OrderRequestDTO request) {
        return service.createOrder(request);
    }
}