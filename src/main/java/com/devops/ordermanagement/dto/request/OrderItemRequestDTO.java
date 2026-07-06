package com.devops.ordermanagement.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItemRequestDTO {
    private Long productId;
    private int quantity;
    private BigDecimal price;
}