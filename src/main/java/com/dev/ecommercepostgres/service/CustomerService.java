package com.dev.ecommercepostgres.service;

import com.dev.ecommercepostgres.entity.Customer;

import java.math.BigDecimal;
import java.util.List;

public interface CustomerService {
    List<Customer> getCustomersWithZeroOrders();
    List<Object[]> getAverageOrderValueByCity();
    List<Customer> getAllCustomers();
    List<Customer> getActiveCustomersByCity(String city);
    BigDecimal getTotalRevenueByCustomer(Long customerId);
    List<Customer> getCustomersWithMoreThanOneOrder();
}
