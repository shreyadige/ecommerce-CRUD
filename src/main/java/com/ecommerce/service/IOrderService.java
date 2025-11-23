package com.ecommerce.service;

import com.ecommerce.model.OrderModel;

import java.util.List;
import java.util.UUID;

public interface IOrderService {

    OrderModel getOrder(final Long orderId);

    void deliverOrder(Long orderId);

    List<OrderModel> getOrders();

    List<OrderModel> getOrderHistory(Long buyerId);

    void cancelOrder(Long orderId);
    String trackOrder(Long orderId);

    void returnOrder(Long orderID);
}
