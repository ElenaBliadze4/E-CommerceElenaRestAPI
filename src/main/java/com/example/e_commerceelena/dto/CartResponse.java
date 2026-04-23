package com.example.e_commerceelena.dto;


import lombok.Data;

import java.util.List;

@Data
public class CartResponse {
    private Long cartId;
    private List<ProductResponse> products;
    private Double totalSum;
}
