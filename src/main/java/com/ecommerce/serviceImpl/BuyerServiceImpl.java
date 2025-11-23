package com.ecommerce.serviceImpl;

import com.ecommerce.dataModel.PaymentType;
import com.ecommerce.dataModel.PlaceOrderRequest;
import com.ecommerce.kafka.model.Notification;
import com.ecommerce.kafka.producer.KafkaProducerService;
import com.ecommerce.model.*;
import com.ecommerce.repository.BuyerRepository;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.service.IBuyerService;
import com.ecommerce.validation.EcommerseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BuyerServiceImpl implements IBuyerService {


    @Autowired
    CartRepository cartRepository;

    @Autowired
    CartItemRepository cartItem;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    BuyerRepository buyerRepository;

    @Autowired
    KafkaProducerService kafkaProducerService;

    @Override
    @Transactional
    public CartModel addOrderToCart(CartModel cartModel) {
        if (cartModel == null || cartModel.getItems() == null || cartModel.getItems().isEmpty()) {
            throw EcommerseException.throwException("CartModel or its items cannot be null or empty", 500, 500);
        }
        List<CartItem> items = cartModel.getItems();
        double totalPrice = 0.0;
        for (CartItem item : items) {
            totalPrice += item.getProduct().getPrice() * item.getQuantity();

        }
        cartModel.setTotalPrice(totalPrice);
        return cartRepository.save(cartModel);
    }

    @Override
    @Transactional
    public void removeProductFromCart(Long productID) {
        CartItem item = cartItem.findById(productID)
                .orElseThrow(() -> EcommerseException.throwException("Product not found with ID: " + productID, 500, 500));

        CartModel cart = item.getCart();
        cart.getItems().remove(item);

        if (cart.getItems().isEmpty()) {
            cartRepository.delete(cart);
        } else {
            cartRepository.save(cart);
        }
    }

    @Override
    public void addAddress(String address, Long buyerId) {
        buyerRepository.saveAddress(address, buyerId);
    }

    @Override
    public void placeOrder(PlaceOrderRequest placeOrderRequest, Long buyerId) {
        if (placeOrderRequest == null || placeOrderRequest.getCart().getItems() == null || placeOrderRequest.getCart().getItems() .isEmpty()) {
            throw EcommerseException.throwException("CartModel or its items cannot be null or empty", 500, 500);
        }
        BuyerModel buyerModel = buyerRepository.findById(placeOrderRequest.getCart().getUserId()).get();
        OrderModel orderModel = new OrderModel();
        orderModel.setTotalPrice(placeOrderRequest.getCart().getTotalPrice());
        orderModel.setCart(placeOrderRequest.getCart());
        List<ProductModel> productList = placeOrderRequest.getCart().getItems().stream().map(t -> t.getProduct()).collect(Collectors.toList());
        orderModel.setProduct(productList);
        orderModel.setBuyer(buyerModel);
        orderModel.setQuantity(placeOrderRequest.getCart().getTotalQuantity());
        orderModel.setPaymentMode(placeOrderRequest.getPaymentMode());
        addAddress(buyerModel.getAddress(), placeOrderRequest.getCart().getUserId());
        getPayment(orderModel);
        orderRepository.save(orderModel);
        productList.forEach(productModel -> {
            productModel.setTotalQuantity(productModel.getTotalQuantity() - placeOrderRequest.getCart().getTotalQuantity());
        });
        sendMessage(orderModel);

    }

    private void sendMessage(OrderModel order) {
        Notification notification = new Notification();
        notification.setEmail(order.getBuyer().getEmail());
        notification.setPhoneNumber(order.getBuyer().getPhoneNumber());
        notification.setMessage("Your order has been placed successfully!");
        kafkaProducerService.sendNotification("user_notifications", notification);

    }


    @Override
    public void  getPayment(OrderModel orderModel) {
        if (orderModel.getPaymentMode() == null) {
            throw EcommerseException.throwException("Invalid payment mode: null", 500, 500);
        }
        PaymentType paymentMode;
        try {
            paymentMode = PaymentType.fromDisplayName(orderModel.getPaymentMode().name());
        } catch (IllegalArgumentException e) {
            throw EcommerseException.throwException(e.getMessage(), 500, 500);
        }
        Double totalPrice = orderModel.getTotalPrice();
        boolean isPaymentSuccess = switch (paymentMode) {
            case CASH_ON_DELIVERY -> {
                orderModel.setPaymentStatus("UNPAID");
                yield true;
            }
            case BANK_TRANSFER -> processBankTransferPayment(orderModel);
            case CREDIT_CARD, DEBIT_CARD -> processCreditCardPayment(orderModel.getTotalPrice());
            case ONLINE -> processOnlinePayment(orderModel.getTotalPrice());
            default -> throw EcommerseException.throwException("Invalid payment mode: " + orderModel.getPaymentMode(), 500, 500);
        };
        if (isPaymentSuccess && !orderModel.getPaymentStatus().equals("UNPAID")) {
            orderModel.setPaymentStatus("PAID");
            orderModel.setTotalPrice(totalPrice);
        }else if (isPaymentSuccess) {
            orderModel.setPaymentStatus("UNPAID");
            orderModel.setTotalPrice(totalPrice);
        }
        else {
            throw EcommerseException.throwException("Payment failed for order ID: " + orderModel.getOrderId(), 500, 500);
        }
    }


    private boolean processOnlinePayment(Double totalPrice) {
        return true;
    }

    private boolean processBankTransferPayment(OrderModel orderModel) {
        if (orderModel.getPaymentMode() == null) {
            throw new IllegalArgumentException("Payment mode cannot be null");
        }
        return orderModel.getPaymentStatus().equals("PAID");
    }

    private Boolean processCreditCardPayment(Double totalPrice) {
        return true;
    }


}
