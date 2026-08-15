package com.dev.ecommercepostgres.service.impl;

import com.dev.ecommercepostgres.entity.Category;
import com.dev.ecommercepostgres.repository.CategoryRepository;
import com.dev.ecommercepostgres.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> getCategoriesWithNoProducts() {
        return categoryRepository.findCategoriesWithNoProducts();
    }
    @Override
    public List<Object[]> getTotalQuantitySoldByCategory() {
        return categoryRepository.findTotalQuantitySoldByCategory();
    }
}
