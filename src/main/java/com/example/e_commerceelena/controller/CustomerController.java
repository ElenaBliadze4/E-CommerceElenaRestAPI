package com.example.e_commerceelena.controller;

import com.example.e_commerceelena.dto.CustomerRequest;
import com.example.e_commerceelena.dto.CustomerResponse;
import com.example.e_commerceelena.entity.Customer;
import com.example.e_commerceelena.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

//    @Operation(summary = "Register",description = "Momxmareblis/Adminis Registratsia")
//    @PostMapping("/register")
//    public ResponseEntity<CustomerResponse> register(@RequestBody CustomerRequest request) {
//        return ResponseEntity.ok(customerService.registerCustomer(request));
//    }
//
//    @Operation(summary = "Login",description = "Momxmareblis/Adminis Logini")
//    @PostMapping("/login")
//    public ResponseEntity<CustomerResponse> login(@RequestParam String email, @RequestParam String password) {
//        return ResponseEntity.ok(customerService.loginCustomer(email, password));
//    }

    @Operation(summary = "MyProfile",description = "Momxmareblis/Adminis Profile")
    @GetMapping("/profile")
    public ResponseEntity<CustomerResponse> getMyProfile(@RequestParam String email) {
        return ResponseEntity.ok(customerService.getMyProfile(email));
    }

    @Operation(summary = "yvela momx.naxva",description = "Administvis yvela momxmareblis naxva ")
    @GetMapping("/admin/all")
    public ResponseEntity<List<CustomerResponse>> getAll() {
        return ResponseEntity.ok(customerService.getAllCustomer());
    }
    @Operation(summary = "id is mix. momx.naxva",description = "Administvis id is mixedvit momxareblis naxva ")
    @GetMapping("/admin/{id}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerResponseById(id));
    }

    @Operation(summary = "Mail is mix. momx.naxva",description = "Administvis mail is mixedvit momxareblis naxva ")
    @GetMapping("/admin/search")
    public ResponseEntity<CustomerResponse> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(customerService.getCustomerByEmail(email));
    }

}
