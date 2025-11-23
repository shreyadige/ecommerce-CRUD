package com.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
public class CartModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items;

    @Column(name = "total_price", nullable = false)
    private Double totalPrice;

    @Column(name = "currency", nullable = false)
    private String currency;

    public int getTotalQuantity() {
        return items != null ? items.stream().mapToInt(CartItem::getQuantity).sum() : 0;
    }

}
