package com.dev.ecommercepostgres.controller;


import com.dev.ecommercepostgres.dto.OrderDTO;
import com.dev.ecommercepostgres.entity.Order;
import com.dev.ecommercepostgres.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    @GetMapping("/desc")
    public List<Order> getOrdersSortedByAmount() {
        return orderService.getAllOrdersSortedByAmount();
    }
    @GetMapping("/above-average")
    public Page<Order> getOrdersAboveAverage(@PageableDefault(size = 5) Pageable pageable) {
        return orderService.getOrdersAboveAverage(pageable);
    }
    @GetMapping("/recent")
    public List<Order> getThreeMostRecentOrders() {
        return orderService.getThreeMostRecentOrders();
    }
    @GetMapping
    public Page<Order> getAllOrders(@PageableDefault(size = 5, sort = "orderDate", direction = Sort.Direction.DESC)
                                        Pageable pageable) {
        return orderService.getAllOrders(pageable);
    }
    @GetMapping("/with-items-and-products")
    public List<Order> getAllOrdersWithItemsAndProducts() {
        return orderService.getAllOrdersWithItemsAndProducts();
    }
}
