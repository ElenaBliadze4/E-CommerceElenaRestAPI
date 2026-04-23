package com.example.e_commerceelena.dto;

import com.example.e_commerceelena.entity.status.UserStatus;
import lombok.Data;

@Data
public class CustomerResponse {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private UserStatus role;
}
