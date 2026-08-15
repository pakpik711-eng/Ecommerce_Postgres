package com.dev.ecommercepostgres.service.impl;

import com.dev.ecommercepostgres.entity.Customer;
import com.dev.ecommercepostgres.repository.CustomerRepository;
import com.dev.ecommercepostgres.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    @Override
    public List<Customer> getCustomersWithZeroOrders() {
        return customerRepository.findCustomersWithZeroOrders();
    }
    @Override
    public List<Object[]> getAverageOrderValueByCity() {
        return customerRepository.findAverageOrderValueByCityForActiveCustomers();
    }
    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAllWithOrders();
    }
    @Override
    public List<Customer> getActiveCustomersByCity(String city) {
        return customerRepository.findByCityAndIsActiveTrue(city);
    }
    @Override
    public BigDecimal getTotalRevenueByCustomer(Long customerId) {
        return customerRepository.getTotalRevenueByCustomer(customerId);
    }
    @Override
    public List<Customer> getCustomersWithMoreThanOneOrder() {
        return customerRepository.findCustomersWithMoreThanOneOrder();
    }
}
