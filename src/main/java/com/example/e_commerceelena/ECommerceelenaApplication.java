package com.example.e_commerceelena;

import com.example.e_commerceelena.entity.Category;
import com.example.e_commerceelena.entity.Customer;
import com.example.e_commerceelena.entity.Order;
import com.example.e_commerceelena.entity.Product;
import com.example.e_commerceelena.entity.status.OrderStatus;
import com.example.e_commerceelena.entity.status.ProductStatus;
import com.example.e_commerceelena.repository.CategoryRepository;
import com.example.e_commerceelena.repository.CustomerRepository;
import com.example.e_commerceelena.repository.OrderRepository;
import com.example.e_commerceelena.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class ECommerceelenaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ECommerceelenaApplication.class, args);
	}

//    @Bean   //shesamowmeblad gamoviyenet bazebis sheqmnisas
//    public CommandLineRunner demo(
//            CustomerRepository customerRepository,
//            CategoryRepository categoryRepository,
//            ProductRepository productRepository,
//            OrderRepository orderRepository) {
//        return (args) -> {
//            // 1. vqmnit da vinaxavt kategorias
//            Category electronics = new Category("Electronics");
//            categoryRepository.save(electronics);
//
//            // 2. vqmnit da vinaxavt moxmarebels
//            Customer elena = new Customer("Elena", "Developer", "elena@example.com", "password123");
//            customerRepository.save(elena);
//
//            // 3. vqmnit gasayid nivts da kategorias vawepebt
//            Product laptop = new Product("MacBook Pro", 2500.0, ProductStatus.Available, electronics);
//            productRepository.save(laptop);
//
//            // 4. orders vqmnit
//            Order firstOrder = new Order(elena, LocalDateTime.now(), 2500.0, OrderStatus.PENDING);
//            orderRepository.save(firstOrder);
//
//            System.out.println("--- Test Data Created Successfully! ---");
//        };
//    }
}


