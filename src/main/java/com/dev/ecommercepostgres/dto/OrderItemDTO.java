package com.dev.ecommercepostgres.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemDTO {

    private Long id;
    private int quantity;
    private BigDecimal price;

    private Long orderId;
    private Long productId;
}