package com.example.e_commerceelena.dto;

import lombok.Data;

@Data
public class CartRequest {
    private Long customerId;
    private Long productId;
    private Integer quantity;
}
