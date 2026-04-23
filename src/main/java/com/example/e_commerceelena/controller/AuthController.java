package com.example.e_commerceelena.controller;

import com.example.e_commerceelena.dto.CustomerRequest;
import com.example.e_commerceelena.dto.CustomerResponse;
import com.example.e_commerceelena.dto.JwtResponseDto;
import com.example.e_commerceelena.dto.LoginRequest;
import com.example.e_commerceelena.security.JwtUtils;
import com.example.e_commerceelena.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody CustomerRequest request) {
        CustomerResponse customer = customerService.registerCustomer(request);

        String accessToken = jwtUtils.generateAccessToken(customer.getEmail());
        String refreshToken = jwtUtils.generateRefreshToken(customer.getEmail());

        return ResponseEntity.ok(new JwtResponseDto(
                accessToken,
                refreshToken,
                customer.getEmail(),
                customer.getRole().name()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String accessToken = jwtUtils.generateAccessToken(userDetails.getUsername());
        String refreshToken = jwtUtils.generateRefreshToken(userDetails.getUsername());
        String role = userDetails.getAuthorities().iterator().next().getAuthority();
        return ResponseEntity.ok(new JwtResponseDto(
                accessToken,
                refreshToken,
                userDetails.getUsername(),
                role
        ));
    }
}
