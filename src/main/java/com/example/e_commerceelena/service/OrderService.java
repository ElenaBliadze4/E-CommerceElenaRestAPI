package com.example.e_commerceelena.service;


import com.example.e_commerceelena.dto.OrderItemRequest;
import com.example.e_commerceelena.dto.OrderItemResponse;
import com.example.e_commerceelena.dto.OrderResponse;
import com.example.e_commerceelena.dto.ProductResponse;
import com.example.e_commerceelena.entity.Customer;
import com.example.e_commerceelena.entity.Order;
import com.example.e_commerceelena.entity.OrderItem;
import com.example.e_commerceelena.entity.Product;
import com.example.e_commerceelena.entity.status.OrderStatus;
import com.example.e_commerceelena.repository.CustomerRepository;
import com.example.e_commerceelena.repository.OrderItemRepository;
import com.example.e_commerceelena.repository.OrderRepository;
import com.example.e_commerceelena.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerService customerService;
    private final OrderItemRepository orderItemRepository;



    @Transactional
    public OrderResponse createOrder(Long customerId, List<OrderItemRequest> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }

        Customer customer = customerService.getCustomerById(customerId);

        // shekvetis obieqts vqmnit
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        // shekvetebis listis sheqmna
        List<OrderItem> orderItems = items.stream().map(itemRequest -> {
            Product product = productRepository.findByIdWithLock(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));

            OrderItem item = new OrderItem();
            item.setOrder(order); // Привязываем к объекту заказа
            item.setProduct(product);
            item.setQuantity(itemRequest.getQuantity());
            item.setPrice(product.getPrice());
            return item;
        }).toList();

        // vaketebt kavshirs da jams vitvlit
        order.setItems(orderItems);
        double total = orderItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        order.setTotalAmount(total);

        // shevinaxot
        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }
//    @Transactional
//    public OrderResponse createOrder(Long customerId, List<OrderItemRequest> items) {
//        if (items == null || items.isEmpty()) {
//            throw new IllegalArgumentException("Order must have at least one item");
//        }
//
//        Customer customer = customerService.getCustomerById(customerId);
//
//        Order order = new Order();
//        order.setCustomer(customer);
//        order.setOrderDate(LocalDateTime.now());
//        order.setStatus(OrderStatus.PENDING);
//
//        Order savedOrder = orderRepository.save(order);
//
//        List<OrderItem> orderItems = items.stream().map(itemRequest -> {
//            Product product = productRepository.findByIdWithLock(itemRequest.getProductId())
//                    .orElseThrow(() -> new RuntimeException("Product not found: " + itemRequest.getProductId()));
//
//            OrderItem item = new OrderItem();
//            item.setOrder(savedOrder);
//            item.setProduct(product);
//            item.setQuantity(itemRequest.getQuantity());
//            item.setPrice(product.getPrice()); // davafiqsirot fasi yidvis momentisas
//            return item;
//        }).toList();
//
//        orderItemRepository.saveAll(orderItems);
//
//        // saerto jamis datvla
//        double total = orderItems.stream()
//                .mapToDouble(item -> item.getPrice() * item.getQuantity())
//                .sum();
//
//        savedOrder.setTotalAmount(total);
//        return mapToResponse(orderRepository.save(savedOrder));
//    }

    //administvis
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    //momxmareblstvis
    public List<OrderResponse> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //orivestvis
    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found!"));
        order.setStatus(newStatus);
        return mapToResponse(orderRepository.save(order));
    }
    @Transactional
    public void deleteOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order with this ID " + orderId + " is not found"));

        orderItemRepository.deleteByOrderId(orderId);
        orderRepository.delete(order);
    }

//    public OrderResponse mapToResponse(Order order) {
//        OrderResponse response = new OrderResponse();
//        response.setOrderId(order.getId());
//        response.setOrderDate(order.getOrderDate());
//        response.setStatus(order.getStatus());
//        response.setTotalAmount(order.getTotalAmount());
//
//        List<OrderItemResponse> itemDtos = orderItemRepository.findByOrderId(order.getId())
//                .stream()
//                .map(item -> {
//                    OrderItemResponse dto = new OrderItemResponse();
//                    dto.setProductName(item.getProduct().getName());
//                    dto.setQuantity(item.getQuantity());
//                    dto.setPriceAtPurchase(item.getPrice());
//
//                    return dto;
//                })
//                .collect(Collectors.toList());
//
//        response.setItems(itemDtos);
//        return response;
//    }

public OrderResponse mapToResponse(Order order) {
    OrderResponse response = new OrderResponse();
    response.setOrderId(order.getId());
    response.setOrderDate(order.getOrderDate());
    response.setStatus(order.getStatus());
    response.setTotalAmount(order.getTotalAmount());

    if (order.getItems() != null) {
        List<OrderItemResponse> itemDtos = order.getItems().stream()
                .map(item -> {
                    OrderItemResponse dto = new OrderItemResponse();
                    dto.setProductName(item.getProduct().getName());
                    dto.setQuantity(item.getQuantity());
                    dto.setPriceAtPurchase(item.getPrice());
                    return dto;
                })
                .collect(Collectors.toList());
        response.setItems(itemDtos);
    }
    return response;
}
}
