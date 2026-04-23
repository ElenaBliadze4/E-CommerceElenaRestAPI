package com.example.e_commerceelena.entity;

import com.example.e_commerceelena.entity.status.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //validatsiis anotatsia
    @NotBlank(message = "Name is required")
    private String firstname;
    private String lastname;

    //validatsiis anotatsia
    @Email(message = "Email format is not correct")
    @Column(unique = true,nullable = false)
    private String email;

    @NotBlank(message = "Password area couldn't be empty")
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private UserStatus role;

    // ert momxmarebels erti cart-i aqvs (waishleba useri waishleba carti cascade-ti)
    @OneToOne (mappedBy = "customer", cascade = CascadeType.ALL)
    @ToString.Exclude
    private Cart cart;

    @OneToMany(mappedBy = "customer")
    @ToString.Exclude
    private List<Order> orders;



    public Customer(String firstname, String lastname, String email, String password, UserStatus role){
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
