package com.ecommerce.dataModel;

import com.ecommerce.model.CartModel;
import lombok.Data;

@Data
public class PlaceOrderRequest {

    CartModel cart;
    PaymentType paymentMode;
}
