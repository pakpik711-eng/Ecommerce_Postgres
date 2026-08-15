package com.dev.ecommercepostgres.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductDTO {

    private Long id;
    private String name;
    private BigDecimal price;

    private List<Long> categoryIds;
}