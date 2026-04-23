package com.example.e_commerceelena.entity;

import com.example.e_commerceelena.entity.status.ProductStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "products")
@Data  // chemi get da set metodebis shemqmneli
@NoArgsConstructor // hibernate stvis mwirdeba
@AllArgsConstructor // konstruqtoristvis mwirdeba (mapperebi)
public class Product {

    @Id //chemi primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Product name is required")
    private String name;
    private Double price;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @ToString.Exclude
    private Category category;

    public Product(String name, Double price, ProductStatus status, Category category){
        this.name = name;
        this.price = price;
        this.status = status;
        this.category = category;
    }
}
