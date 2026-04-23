package com.example.e_commerceelena.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "cart_id")
    @ToString.Exclude
    private Cart cart;

    @ManyToOne
    @JoinColumn(name = "order_id")
    @ToString.Exclude
    private Order order;

    public OrderItem(Product product,Integer quantity, Double price, Cart cart){
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.cart = cart;
    }

    public OrderItem(Product product, Integer quantity, Double price, Order order){
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.order = order;
    }
}
