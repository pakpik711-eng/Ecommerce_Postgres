package com.dev.ecommercepostgres.repository;

import com.dev.ecommercepostgres.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
    @Query("""
       SELECT oi
       FROM OrderItem oi
       JOIN FETCH oi.product
       WHERE oi.order.id = :orderId
       """)
    List<OrderItem> findItemsByOrderId(Long orderId);
}
