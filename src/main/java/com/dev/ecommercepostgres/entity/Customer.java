package com.dev.ecommercepostgres.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "customer")
@Data
public class Customer {
    @Id
    private Long id;
    private String name;
    private String city;
    private Boolean isActive;

    @OneToMany(mappedBy = "customer")
    private List<Order> orders;



}
