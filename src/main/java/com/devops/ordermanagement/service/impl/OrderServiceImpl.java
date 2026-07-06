package com.devops.ordermanagement.service.impl;

import com.devops.ordermanagement.dto.request.OrderItemRequestDTO;
import com.devops.ordermanagement.dto.request.OrderRequestDTO;
import com.devops.ordermanagement.entity.Order;
import com.devops.ordermanagement.entity.OrderItem;
import com.devops.ordermanagement.enums.OrderStatus;
import com.devops.ordermanagement.repository.OrderRepository;
import com.devops.ordermanagement.service.OrderService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(OrderRequestDTO request) {

        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);

        BigDecimal total = BigDecimal.ZERO;

        if (request.getItems() != null) {

            for (OrderItemRequestDTO dto : request.getItems()) {

                OrderItem item = new OrderItem();
                item.setQuantity(dto.getQuantity());
                item.setPrice(dto.getPrice());
                item.setOrder(order);

                order.getOrderItems().add(item);

                total = total.add(
                    dto.getPrice().multiply(BigDecimal.valueOf(dto.getQuantity()))
                );
            }
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}