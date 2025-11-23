package com.ecommerce.controller;

import com.ecommerce.model.OrderModel;
import com.ecommerce.model.ProductModel;

import java.util.UUID;

public interface SellerController {

    ProductModel addProducts(ProductModel productModel);
    OrderModel getOrder(final Long orderId);
    ProductModel updateProduct(final Long productId,ProductModel productModel);
    void deleteProduct(final Long productId);
    void deliverOrder(Long orderId);
    ProductModel getProduct(final Long productId);

}
