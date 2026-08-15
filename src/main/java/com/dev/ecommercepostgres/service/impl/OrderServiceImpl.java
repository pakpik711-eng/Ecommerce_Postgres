package com.dev.ecommercepostgres.service.impl;

import com.dev.ecommercepostgres.dto.OrderDTO;
import com.dev.ecommercepostgres.entity.Order;
import com.dev.ecommercepostgres.repository.OrderRepository;
import com.dev.ecommercepostgres.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Override
    public List<Order> getAllOrdersSortedByAmount() {
        return orderRepository.findAllByOrderByTotalAmountDesc();
    }
    @Override
    public Page<Order> getOrdersAboveAverage(Pageable pageable) {
        return orderRepository.findOrdersAboveAverage(pageable);
    }
    @Override
    public List<Order> getThreeMostRecentOrders() {
        return orderRepository.findThreeMostRecentOrders();
    }
    @Override
    public Page<Order> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }
    public List<Order> getAllOrdersWithItemsAndProducts() {
        return orderRepository.findAllWithItemsAndProducts();
    }
}
