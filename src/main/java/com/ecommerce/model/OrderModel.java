package com.ecommerce.model;

import com.ecommerce.dataModel.PaymentType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Data
public class OrderModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;

    @ManyToMany
    @JoinTable(name = "product_order", joinColumns = @JoinColumn(name = "order_id"), inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<ProductModel> product;

    @OneToOne
    @JoinColumn(name = "cart_id")
    private CartModel cart;

    private Integer quantity;

    private PaymentType paymentMode;

    @ManyToOne
    @JoinTable(name = "buyer_order", joinColumns = @JoinColumn(name = "order_id"), inverseJoinColumns = @JoinColumn(name = "buyer_id"))
    private BuyerModel buyer;

    private Double totalPrice;

    private String paymentStatus;

    private String orderStatus;
    private LocalDate deliveryDate;
}
