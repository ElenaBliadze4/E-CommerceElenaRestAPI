package com.example.e_commerceelena.dto;

import com.example.e_commerceelena.entity.status.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponseDto {
    private String accessToken;
    private String refreshToken;
    private String email;
    private String role;
}
