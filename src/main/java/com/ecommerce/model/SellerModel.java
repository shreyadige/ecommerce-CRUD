package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class SellerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long sellerId;

    private String name;

    private String address;


}
