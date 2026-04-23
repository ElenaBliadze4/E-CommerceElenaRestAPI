package com.example.e_commerceelena.service;

import com.example.e_commerceelena.dto.OrderItemResponse;
import com.example.e_commerceelena.entity.OrderItem;
import com.example.e_commerceelena.repository.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;


    //sistemistvis - shekvetis shenaxva (shekvetis gasaformeblad)
    public OrderItem saveOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }

    //orivestvis - shekvetis detalebis sanaxavad
    public List<OrderItemResponse> getItemsByOrderId(Long orderId) {
        return orderItemRepository.findByOrderId(orderId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //Administvis konkretuli natsilis sanaxavad id is mixedvit
    public OrderItemResponse getOrderItemById(Long id) {
        OrderItem item = orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderItem not found with id: " + id));
        return mapToResponse(item);
    }

    public OrderItemResponse mapToResponse(OrderItem item) {
        OrderItemResponse dto = new OrderItemResponse();
        dto.setProductName(item.getProduct().getName());
        dto.setQuantity(item.getQuantity());
        dto.setPriceAtPurchase(item.getPrice());
        return dto;
    }

}
