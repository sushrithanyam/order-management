package com.devops.ordermanagement.service;

import com.devops.ordermanagement.dto.request.OrderRequestDTO;
import com.devops.ordermanagement.entity.Order;

public interface OrderService {

    Order createOrder(OrderRequestDTO request);
}