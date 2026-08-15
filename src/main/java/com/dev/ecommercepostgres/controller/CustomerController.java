package com.dev.ecommercepostgres.controller;

import com.dev.ecommercepostgres.entity.Customer;
import com.dev.ecommercepostgres.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;


@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    @GetMapping("/zero-orders")
    public List<Customer> getCustomersWithZeroOrders() {
        return customerService.getCustomersWithZeroOrders();
    }
    @GetMapping("/average-order-value-by-city")
    public List<Object[]> getAverageOrderValueByCity() {
        return customerService.getAverageOrderValueByCity();
    }
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
    @GetMapping("/active")
    public List<Customer> getActiveCustomersByCity(@RequestParam String city) {
        return customerService.getActiveCustomersByCity(city);
    }
    @GetMapping("/revenue/{customerId}")
    public BigDecimal getCustomerRevenue(@PathVariable Long customerId) {
        return customerService.getTotalRevenueByCustomer(customerId);
    }
    @GetMapping("/more-than-one-order")
    public List<Customer> getCustomersWithMoreThanOneOrder() {
        return customerService.getCustomersWithMoreThanOneOrder();
    }
}
