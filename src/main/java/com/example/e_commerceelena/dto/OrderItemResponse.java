package com.example.e_commerceelena.dto;

import lombok.Data;

@Data
public class OrderItemResponse {
    private String productName;
    private Integer quantity;
    private Double priceAtPurchase;

}
