package com.dev.ecommercepostgres.service;

import com.dev.ecommercepostgres.entity.OrderItem;

import java.util.List;

public interface OrderItemService {
    List<OrderItem> getItemsByOrderId(Long orderId);
}
