package com.dev.ecommercepostgres.repository;

import com.dev.ecommercepostgres.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

    @Query("""
SELECT c FROM Customer c LEFT JOIN c.orders o WHERE o.id IS NULL
""")
    List<Customer> findCustomersWithZeroOrders();

@Query("""
SELECT c.city, AVG(o.totalAmount) FROM Customer c JOIN c.orders o WHERE c.isActive=true GROUP BY c.city
""")
List<Object[]> findAverageOrderValueByCityForActiveCustomers();

    @Query("""
       SELECT DISTINCT c
       FROM Customer c
       LEFT JOIN FETCH c.orders
       """)
    List<Customer> findAllWithOrders();

    List<Customer> findByCityAndIsActiveTrue(String city);

    @Query("""
       SELECT SUM(o.totalAmount)
       FROM Order o
       WHERE o.customer.id = :customerId
       """)
    BigDecimal getTotalRevenueByCustomer(Long customerId);

    @Query("""
       SELECT c
       FROM Customer c
       JOIN c.orders o
       GROUP BY c
       HAVING COUNT(o) > 1
       """)
    List<Customer> findCustomersWithMoreThanOneOrder();
}
