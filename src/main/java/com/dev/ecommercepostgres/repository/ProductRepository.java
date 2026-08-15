package com.dev.ecommercepostgres.repository;

import com.dev.ecommercepostgres.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {
    @Query("""
       SELECT DISTINCT p
       FROM Product p
       LEFT JOIN FETCH p.categoryList
       """)
    List<Product> findAllProductsWithCategories();

    @Query("""
       SELECT p.id, p.name, SUM(oi.quantity * oi.price)
       FROM Product p
       JOIN p.orderItems oi
       GROUP BY p.id, p.name
       ORDER BY SUM(oi.quantity * oi.price) DESC
       """)
    List<Object[]> findProductRevenue();


    @Query("""
       SELECT DISTINCT p
       FROM Product p
       LEFT JOIN FETCH p.categoryList
       """)
    List<Product> findAllWithCategories();
}
