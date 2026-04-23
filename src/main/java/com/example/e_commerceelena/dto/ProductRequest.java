package com.example.e_commerceelena.dto;

import com.example.e_commerceelena.entity.status.ProductStatus;
import lombok.Data;

@Data
public class ProductRequest {
    private String name;
    private Double price;
    private ProductStatus status;
    private Long categoryId;
}