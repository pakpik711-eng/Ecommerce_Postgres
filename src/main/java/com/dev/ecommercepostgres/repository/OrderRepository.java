package com.dev.ecommercepostgres.repository;

import com.dev.ecommercepostgres.dto.OrderDTO;
import com.dev.ecommercepostgres.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {

    List<Order> findAllByOrderByTotalAmountDesc();
    @Query("""
    SELECT o
    FROM Order o
    WHERE o.totalAmount > (
        SELECT AVG(o2.totalAmount)
        FROM Order o2
    )
""")
    Page<Order> findOrdersAboveAverage(Pageable pageable);

    @Query(
            value = """
            SELECT *
            FROM orders
            ORDER BY order_date DESC
            LIMIT 3
            """,
            nativeQuery = true
    )
    List<Order> findThreeMostRecentOrders();

    Page<Order> findAll(Pageable pageable);
    @Query("""
       SELECT DISTINCT o
       FROM Order o
       LEFT JOIN FETCH o.orderItems oi
       LEFT JOIN FETCH oi.product
       """)
    List<Order> findAllWithItemsAndProducts();
}
