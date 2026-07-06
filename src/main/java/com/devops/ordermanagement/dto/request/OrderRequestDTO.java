package com.devops.ordermanagement.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {
    private Long customerId;
    private List<OrderItemRequestDTO> items;
}