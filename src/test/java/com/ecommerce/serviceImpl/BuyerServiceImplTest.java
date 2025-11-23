package com.ecommerce.serviceImpl;

import com.ecommerce.dataModel.PaymentType;
import com.ecommerce.dataModel.PlaceOrderRequest;
import com.ecommerce.model.*;
import com.ecommerce.repository.BuyerRepository;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.validation.EcommerseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class BuyerServiceImplTest {
    @InjectMocks
    private BuyerServiceImpl buyerService;

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CartItemRepository cartItemRepository;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private BuyerRepository buyerRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddOrderToCart_Success() {
        CartModel cartModel = new CartModel();
        CartItem item = new CartItem();
        ProductModel product = new ProductModel();
        product.setPrice(100.0);
        item.setProduct(product);
        item.setQuantity(2);
        List<CartItem> items = new ArrayList<>();
        items.add(item);
        cartModel.setItems(items);

        when(cartRepository.save(cartModel)).thenReturn(cartModel);

        CartModel result = buyerService.addOrderToCart(cartModel);

        assertNotNull(result);
        assertEquals(200.0, result.getTotalPrice());
        verify(cartRepository, times(1)).save(cartModel);
    }

    @Test
    void testAddOrderToCart_NullCart_ThrowsException() {
        Exception exception = assertThrows(EcommerseException.class, () -> buyerService.addOrderToCart(null));
        assertEquals("CartModel or its items cannot be null or empty", exception.getMessage());
    }

    @Test
    void testRemoveProductFromCart_Success() {
        Long productId = ThreadLocalRandom.current().nextLong(1, Long.MAX_VALUE);
        CartItem cartItem = new CartItem();
        CartModel cartModel = new CartModel();
        cartModel.setItems(new ArrayList<>());
        cartItem.setCart(cartModel);

        when(cartItemRepository.findById(productId)).thenReturn(Optional.of(cartItem));

        buyerService.removeProductFromCart(productId);

        verify(cartItemRepository, times(1)).findById(productId);
        verify(cartRepository, times(1)).delete(cartModel);
    }

    @Test
    void testRemoveProductFromCart_ProductNotFound_ThrowsException() {
        Long productId = ThreadLocalRandom.current().nextLong(1, Long.MAX_VALUE);

        when(cartItemRepository.findById(productId)).thenReturn(Optional.empty());

        Exception exception = assertThrows(EcommerseException.class, () -> buyerService.removeProductFromCart(productId));
        assertEquals("Product not found with ID: " + productId, exception.getMessage());
    }

    @Test
    void testPlaceOrder_Success() {
        Long buyerId = ThreadLocalRandom.current().nextLong(1, Long.MAX_VALUE);
        PlaceOrderRequest placeOrderRequest = new PlaceOrderRequest();
        CartModel cartModel = new CartModel();
        List<CartItem> items = new ArrayList<>();
        CartItem item = new CartItem();
        ProductModel product = new ProductModel();
        product.setPrice(100.0);
        product.setTotalQuantity(10);

        item.setProduct(product);
        item.setQuantity(2);
        items.add(item);
        cartModel.setItems(items);
        cartModel.setTotalPrice(200.0);
        placeOrderRequest.setCart(cartModel);
        placeOrderRequest.setPaymentMode(PaymentType.CASH_ON_DELIVERY);

        BuyerModel buyerModel = new BuyerModel();
        buyerModel.setAddress("Test Address");

        when(buyerRepository.findById(cartModel.getUserId())).thenReturn(Optional.of(buyerModel));
        when(orderRepository.save(any(OrderModel.class))).thenReturn(new OrderModel());

        buyerService.placeOrder(placeOrderRequest, buyerId);

        verify(orderRepository, times(1)).save(any(OrderModel.class));
    }

    @Test
    void testPlaceOrder_NullCart_ThrowsException() {
        Exception exception = assertThrows(EcommerseException.class, () -> buyerService.placeOrder(null, ThreadLocalRandom.current().nextLong(1, Long.MAX_VALUE)));
        assertEquals("CartModel or its items cannot be null or empty", exception.getMessage());
    }

    @Test
    void testGetPayment_CashOnDelivery_Success() {
        OrderModel orderModel = new OrderModel();
        orderModel.setPaymentMode(PaymentType.CASH_ON_DELIVERY);
        orderModel.setTotalPrice(200.0);

        buyerService.getPayment(orderModel);

        assertEquals("UNPAID", orderModel.getPaymentStatus());
    }

    @Test
    void testGetPayment_InvalidPaymentMode_ThrowsException() {
        OrderModel orderModel = new OrderModel();
        orderModel.setPaymentMode(null);

        Exception exception = assertThrows(EcommerseException.class, () -> buyerService.getPayment(orderModel));
        assertEquals("Invalid payment mode: null", exception.getMessage());
    }

}
