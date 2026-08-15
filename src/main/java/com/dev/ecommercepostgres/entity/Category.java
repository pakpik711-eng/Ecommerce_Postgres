package com.dev.ecommercepostgres.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "category")
@Data
public class Category {
    @Id
    private Long id;
    private String name;

    @ManyToMany(mappedBy = "categoryList")
    private List<Product> productList;

}
