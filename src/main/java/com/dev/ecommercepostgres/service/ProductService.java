package com.dev.ecommercepostgres.service;

import com.dev.ecommercepostgres.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProductsWithCategories();
    List<Object[]> getProductRevenue();

}
