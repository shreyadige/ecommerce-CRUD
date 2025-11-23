package com.ecommerce.repository;

import com.ecommerce.model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<OrderModel,Long> {
    List<OrderModel> findByOrderId(Long orderId);

    @Query("SELECT o FROM OrderModel o JOIN o.buyer b WHERE b.buyerId = :buyerId")
    List<OrderModel> findOrderHistoryByBuyerId(@Param("buyerId") Long buyerId);

}
