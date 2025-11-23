package com.ecommerce.service;

import com.ecommerce.dataModel.PlaceOrderRequest;
import com.ecommerce.model.CartModel;
import com.ecommerce.model.OrderModel;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public interface IBuyerService {

CartModel addOrderToCart(CartModel cartModel);

void removeProductFromCart(Long productID);

void addAddress(String address, Long buyerId);

void placeOrder(PlaceOrderRequest placeOrderRequest, Long buyerId);
void getPayment(OrderModel orderModel);


}
