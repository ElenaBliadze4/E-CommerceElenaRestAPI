package com.example.e_commerceelena.service;

import com.example.e_commerceelena.dto.CustomerResponse;
import com.example.e_commerceelena.entity.Cart;
import com.example.e_commerceelena.entity.Customer;
import com.example.e_commerceelena.entity.status.UserStatus;
import com.example.e_commerceelena.repository.CustomerRepository;
import com.example.e_commerceelena.dto.CustomerRequest;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.internal.constraintvalidators.bv.EmailValidator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    //orive
    public CustomerResponse registerCustomer(CustomerRequest request){
        if(request.getEmail() == null || !request.getEmail().contains("@")){
            throw new IllegalArgumentException("Invalid email format!");
        }
        if (customerRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Customer with this email already exists!");
        }
        Customer customer = new Customer();
        customer.setFirstname(request.getFirstname());
        customer.setLastname(request.getLastname());
        customer.setEmail(request.getEmail());
//        customer.setPassword(request.getPassword());
        customer.setPassword(passwordEncoder.encode(request.getPassword()));

        if (customer.getEmail().endsWith("@elena-shop.com")) {
            customer.setRole(UserStatus.ROLE_ADMIN);
        } else {
            customer.setRole(UserStatus.ROLE_CUSTOMER);
        }
        Cart cart = new Cart();
        cart.setCustomer(customer);
        customer.setCart(cart);
        Customer savedCustomer = customerRepository.save(customer);

        return mapToResponse(savedCustomer);
    }

//    //orive
//    public CustomerResponse loginCustomer(String email, String password) {
//        Customer customer = customerRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User with this email not found!"));
//
//        if (!customer.getPassword().equals(password)){
//            throw new IllegalArgumentException("Wrong Password!");
//        }
//        return mapToResponse(customer);
//    }

    public boolean checkPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    //orive
    public CustomerResponse getMyProfile(String email){
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
        return mapToResponse(customer);
    }

    //administvis
    public List<CustomerResponse> getAllCustomer(){
        return customerRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //administvis
    public CustomerResponse getCustomerResponseById(Long id) {
    return mapToResponse(getCustomerById(id));
    }
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    //administvis
    public CustomerResponse getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found with email: " + email));
        return mapToResponse(customer);

    }
    public CustomerResponse mapToResponse(Customer customer) {
        CustomerResponse response = new CustomerResponse();
        response.setId(customer.getId());
        response.setFirstname(customer.getFirstname());
        response.setLastname(customer.getLastname());
        response.setEmail(customer.getEmail());
        response.setRole(customer.getRole());
        return response;
    }

}
