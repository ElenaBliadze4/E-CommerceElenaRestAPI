package com.example.e_commerceelena.repository;

import com.example.e_commerceelena.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order>findByCustomerId(Long customerId);
}
