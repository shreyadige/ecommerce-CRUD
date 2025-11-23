package com.ecommerce.security.repository;

import com.ecommerce.security.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<com.ecommerce.security.model.UserModel, Long> {
    Optional<UserModel> findByUsername(String username);
}

