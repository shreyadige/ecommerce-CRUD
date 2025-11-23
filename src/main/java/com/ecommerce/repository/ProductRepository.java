package com.ecommerce.repository;

import com.ecommerce.model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Long> {

    @Query("SELECT p FROM ProductModel p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')) or LOWER(p.description) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<ProductModel> findByProductNameLike(@Param("name") String productName);
}

