package com.ecommerce.security.service;

import com.ecommerce.model.BuyerModel;
import com.ecommerce.repository.BuyerRepository;
import com.ecommerce.security.constants.Role;
import com.ecommerce.security.model.RoleModel;
import com.ecommerce.security.model.UserModel;
import com.ecommerce.security.repository.RoleRepository;
import com.ecommerce.security.repository.UserRepository;
import com.ecommerce.validation.EcommerseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    BuyerRepository buyerRepository;

    public com.ecommerce.security.model.UserModel registerUser(UserModel userModel) {
        com.ecommerce.security.model.UserModel user = new UserModel();
        user.setUsername(userModel.getUsername());
        user.setPassword(new BCryptPasswordEncoder().encode(userModel.getPassword()));
        if (userModel.getRoles() == null || userModel.getRoles().isEmpty()) {
            throw EcommerseException.throwException("Roles Cannot be Empty", 500, 500);

        }
        Set<RoleModel> roles = userModel.getRoles().stream()
                .map(role -> roleRepository.findByRoleName(role.getRoleName())
                        .orElseThrow(() -> EcommerseException.throwException("Role not found", 500, 500)))
                .collect(Collectors.toSet());
        user.setRoles(roles);
        user.setEmail(userModel.getEmail());
        user.setPhoneNumber(userModel.getPhoneNumber());
        UserModel saveUser = userRepository.save(user);
        if (roles.stream().anyMatch(role -> role.getRoleName().equalsIgnoreCase("BUYER"))) {
            BuyerModel buyerModel = new BuyerModel();
            buyerModel.setName(saveUser.getUsername());
            buyerModel.setEmail(saveUser.getEmail());
            buyerModel.setPhoneNumber(saveUser.getPhoneNumber());
            buyerModel.setUser(saveUser);
            buyerRepository.save(buyerModel);
        }

        return saveUser;
    }
}

