package com.dev.ecommercepostgres.service;

import com.dev.ecommercepostgres.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getCategoriesWithNoProducts();
    List<Object[]> getTotalQuantitySoldByCategory();
}
