package com.dev.ecommercepostgres.service.impl;

import com.dev.ecommercepostgres.entity.OrderItem;
import com.dev.ecommercepostgres.repository.OrderItemRepository;
import com.dev.ecommercepostgres.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderItemServiceImpl implements OrderItemService {
    private final OrderItemRepository orderItemRepository;
    @Override
    public List<OrderItem> getItemsByOrderId(Long orderId) {
        return orderItemRepository.findItemsByOrderId(orderId);
    }
}
