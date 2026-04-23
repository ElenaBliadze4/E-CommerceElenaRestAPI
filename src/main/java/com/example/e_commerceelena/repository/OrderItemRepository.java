package com.example.e_commerceelena.repository;

import com.example.e_commerceelena.entity.Cart;
import com.example.e_commerceelena.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrderItemRepository extends JpaRepository <OrderItem, Long>{
    List<OrderItem>findByOrderId(Long orderId);
    void deleteByOrderId(Long orderId);
}
