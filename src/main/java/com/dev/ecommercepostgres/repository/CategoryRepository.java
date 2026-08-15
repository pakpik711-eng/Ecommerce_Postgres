package com.dev.ecommercepostgres.repository;

import com.dev.ecommercepostgres.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    @Query("""
       SELECT c
       FROM Category c
       LEFT JOIN c.productList p
       WHERE p.id IS NULL
       """)
    List<Category> findCategoriesWithNoProducts();
    @Query("""
       SELECT c.id, c.name, SUM(oi.quantity)
       FROM Category c
       JOIN c.productList p
       JOIN p.orderItems oi
       GROUP BY c.id, c.name
       """)
    List<Object[]> findTotalQuantitySoldByCategory();
}
