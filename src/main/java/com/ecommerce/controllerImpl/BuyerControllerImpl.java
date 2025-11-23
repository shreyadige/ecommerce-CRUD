package com.ecommerce.controllerImpl;

import com.ecommerce.controller.BuyerController;
import com.ecommerce.dataModel.PlaceOrderRequest;
import com.ecommerce.model.CartModel;
import com.ecommerce.model.OrderModel;
import com.ecommerce.model.ProductModel;
import com.ecommerce.service.IBuyerService;
import com.ecommerce.service.IOrderService;
import com.ecommerce.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/buyer")
public class BuyerControllerImpl implements BuyerController {

    @Autowired
    IOrderService iOrderService;

    @Autowired
    IBuyerService buyerService;

    @Autowired
    IProductService productService;

    @PostMapping("/addProductToCart")
    @Override
    public CartModel addProductToCart(@RequestBody CartModel cartModel) {

        return buyerService.addOrderToCart(cartModel);
    }

    @DeleteMapping("/delete/{productIDID}")
    @Override
    public void removeProductFromCart(@PathVariable Long productId) {
        buyerService.removeProductFromCart(productId);

    }

    @GetMapping("/orderHistory/{buyerId}")
    @Override
    public List<OrderModel> getOrderHistory(@PathVariable Long buyerId) {
        return iOrderService.getOrderHistory(buyerId);
    }

    @GetMapping("/search/{productName}")
    @Override
    public List<ProductModel> searchProductByName(@PathVariable String productName) {
        return productService.searchProductByName(productName);
    }


    @GetMapping("/cart/{buyerId}")
    @Override
    public CartModel getCartByBuyerId(@PathVariable Long buyerId) {
        return null;
    }

    @Override
    @PostMapping("/placeOrder/{buyerId}")
    public void placeOrder(@PathVariable Long buyerId, @RequestBody PlaceOrderRequest placeOrderRequest) {
        buyerService.placeOrder(placeOrderRequest,buyerId);

    }

    @DeleteMapping("/cancelOrder/{orderId}")
    @Override
    public void cancelOrder(@PathVariable Long orderId) {
        iOrderService.cancelOrder(orderId);

    }

    @GetMapping("/trackOrder/{orderId}")
    @Override
    public String trackOrder(@PathVariable Long orderId) {
        return iOrderService.trackOrder(orderId);

    }

    @GetMapping("/returnOrder/{orderId}")
    @Override
    public void returnOrder(@PathVariable Long orderId) {
        iOrderService.returnOrder(orderId);

    }

    @GetMapping("/orderDetails/{orderId}")
    @Override
    public void getOrderDetails(@PathVariable Long orderId) {
        iOrderService.getOrder(orderId);

    }

    @GetMapping("/product/cart/{buyerId}")
    @Override
    public CartModel getProductsFromCart(@PathVariable Long buyerId) {
        return null;
    }

}
