package com.ecommerce.repository;

import com.ecommerce.model.adminModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AdminRepository extends JpaRepository<adminModel, Long> {

}
