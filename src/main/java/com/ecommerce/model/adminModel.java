package com.ecommerce.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class adminModel {

    @Id
    private UUID id;

    private String name;

}
