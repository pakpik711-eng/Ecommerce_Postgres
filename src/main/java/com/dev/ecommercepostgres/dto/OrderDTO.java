package com.dev.ecommercepostgres.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {

    private Long id;
    private BigDecimal totalAmount;
    private LocalDateTime orderDate;

    private Long customerId;

    private List<OrderItemDTO> orderItems;
}