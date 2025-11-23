package com.ecommerce.controller;

import com.ecommerce.dataModel.PlaceOrderRequest;
import com.ecommerce.model.BuyerModel;
import com.ecommerce.model.CartModel;
import com.ecommerce.model.OrderModel;
import com.ecommerce.model.ProductModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.UUID;

public interface BuyerController {

    CartModel addProductToCart(CartModel cartModel);
    void removeProductFromCart( Long productId) ;

    List<OrderModel> getOrderHistory(Long buyerId);

    List<ProductModel> searchProductByName(String productName);

   CartModel getCartByBuyerId(Long buyerId);

    void placeOrder(Long buyerId, PlaceOrderRequest placeOrderRequest);

    void cancelOrder(Long orderId);

    String trackOrder(Long orderId);

    void returnOrder(Long orderId);

    void getOrderDetails(Long orderId);


    CartModel getProductsFromCart(Long buyerId);
}
