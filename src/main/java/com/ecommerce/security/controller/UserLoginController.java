package com.ecommerce.security.controller;

import com.ecommerce.security.model.UserModel;
import com.ecommerce.security.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserLoginController {

    @Autowired
    private UserService service;


    @PostMapping("/register")
    public UserModel register(@RequestBody UserModel user) {
        return service.registerUser(user);

    }
}