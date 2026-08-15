package com.dev.ecommercepostgres.service.impl;

import com.dev.ecommercepostgres.entity.Product;
import com.dev.ecommercepostgres.repository.ProductRepository;
import com.dev.ecommercepostgres.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    @Override
    public List<Product> getAllProductsWithCategories() {
        return productRepository.findAllProductsWithCategories();
    }
    @Override
    public List<Object[]> getProductRevenue() {
        return productRepository.findProductRevenue();
    }

}
