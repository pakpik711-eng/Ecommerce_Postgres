package com.dev.ecommercepostgres.dto;

import lombok.Data;

@Data
public class CustomerDTO {

    private Long id;
    private String name;
    private String city;
    private Boolean isActive;
}