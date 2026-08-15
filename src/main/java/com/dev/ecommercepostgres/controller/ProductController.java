package com.dev.ecommercepostgres.controller;

import com.dev.ecommercepostgres.entity.Product;
import com.dev.ecommercepostgres.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping("/with-categories")
    public List<Product> getAllProductsWithCategories() {
        return productService.getAllProductsWithCategories();
    }
    @GetMapping("/revenue")
    public List<Object[]> getProductRevenue() {
        return productService.getProductRevenue();
    }

}
