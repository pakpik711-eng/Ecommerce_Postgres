package com.dev.ecommercepostgres.service;

import com.dev.ecommercepostgres.dto.OrderDTO;
import com.dev.ecommercepostgres.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OrderService {
    List<Order> getAllOrdersSortedByAmount();
    Page<Order> getOrdersAboveAverage(Pageable pageable);
    List<Order> getThreeMostRecentOrders();
    Page<Order> getAllOrders(Pageable pageable);
    List<Order> getAllOrdersWithItemsAndProducts();
}
