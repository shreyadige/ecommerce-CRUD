package com.ecommerce.serviceImpl;

import com.ecommerce.dataModel.PaymentType;
import com.ecommerce.kafka.model.Notification;
import com.ecommerce.kafka.producer.KafkaProducerService;
import com.ecommerce.model.OrderModel;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.service.IOrderService;
import com.ecommerce.validation.EcommerseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderServiceImpl implements IOrderService {
    @Autowired
    OrderRepository orderRepository;

    @Autowired
    BuyerServiceImpl buyerService;

    @Autowired
    KafkaProducerService kafkaProducerService;

    @Override
    public OrderModel getOrder(Long orderId) {
        Optional<OrderModel> order = orderRepository.findById(orderId);
        return order.orElse(null);
    }

    @Override
    public void deliverOrder(Long orderId) {
        OrderModel order = orderRepository.findById(orderId)
                .orElseThrow(() -> EcommerseException.throwException("Order not found with ID: " + orderId,404,404));
        if(order.getPaymentMode().equals(PaymentType.CASH_ON_DELIVERY) && order.getPaymentStatus().equalsIgnoreCase("UNPAID")) {
            order.setPaymentStatus("PAID");
        }
        order.setOrderStatus("Delivered");
        order.setDeliveryDate(java.time.LocalDate.now());
        orderRepository.save(order);
        sendMessage(order);
    }

    private void sendMessage(OrderModel order) {
        Notification notification = new Notification();
        notification.setEmail(order.getBuyer().getEmail());
        notification.setPhoneNumber(order.getBuyer().getPhoneNumber());
        if (order.getOrderStatus().equalsIgnoreCase("Delivered")) {
            notification.setMessage("Your order with ID: " + order.getOrderId() + " has been delivered successfully.");
        } else if (order.getOrderStatus().equalsIgnoreCase("Cancelled")) {
            notification.setMessage("Your order with ID: " + order.getOrderId() + " is cancelled.");
        }
        kafkaProducerService.sendNotification("user_notifications",notification);
    }

    @Override
    public List<OrderModel> getOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<OrderModel> getOrderHistory(Long buyerId) {
        List<OrderModel> orderHistoryByBuyerId = orderRepository.findOrderHistoryByBuyerId(buyerId);
        if (orderHistoryByBuyerId.isEmpty()) {
            throw EcommerseException.throwException("No order history found for buyer ID: " + buyerId,404,404);
        }
        return orderHistoryByBuyerId;
    }

    @Override
    public void cancelOrder(Long orderId) {
        OrderModel order = orderRepository.findById(orderId)
                .orElseThrow(() ->EcommerseException.throwException("Order not found with ID: " + orderId,404 ,404));
        order.setOrderStatus("Cancelled");
        order.setDeliveryDate(java.time.LocalDate.now());
        order.getProduct().forEach(productModel -> {
            productModel.setTotalQuantity((productModel.getTotalQuantity() + order.getQuantity()));
        });
        orderRepository.deleteById(orderId);
        sendMessage(order);
    }

    @Override
    public String trackOrder(Long orderId) {
        OrderModel order = orderRepository.findById(orderId)
                .orElseThrow(() -> EcommerseException.throwException("Order not found with ID: " + orderId,404,404));
        return order.getOrderStatus();


    }

    @Override
    public void returnOrder(Long orderID) {
        OrderModel order = orderRepository.findById(orderID)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with ID: " + orderID));
        order.getProduct().forEach(productModel ->{
            productModel.setTotalQuantity((productModel.getTotalQuantity() + order.getQuantity()));
        });
        order.setOrderStatus("Returned");
        orderRepository.save(order);
    }
}
