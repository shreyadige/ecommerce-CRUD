package com.ecommerce.repository;

import com.ecommerce.model.BuyerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BuyerRepository extends JpaRepository<BuyerModel, Long> {


    @Query("UPDATE BuyerModel b SET b.address = :address WHERE b.id = :buyerId")
    void saveAddress(@Param("address") String address, @Param("buyerId") Long buyerId);

}
