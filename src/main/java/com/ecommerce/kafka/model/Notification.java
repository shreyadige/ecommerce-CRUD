package com.ecommerce.kafka.model;

import lombok.Data;

@Data
public class Notification {
    private String email;
    private String phoneNumber;
    private String message;


}