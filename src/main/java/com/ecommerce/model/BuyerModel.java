package com.ecommerce.model;

import com.ecommerce.security.model.UserModel;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
public class BuyerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long buyerId;

    @OneToMany(mappedBy = "buyer")
    private List<OrderModel> orders;

    private String address;
    private String phoneNumber;

    private String name;

    private String email;
    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private UserModel user;
}
