package com.ecommerce.controllerImpl;

import com.ecommerce.controller.SellerController;
import com.ecommerce.model.OrderModel;
import com.ecommerce.model.ProductModel;
import com.ecommerce.service.IOrderService;
import com.ecommerce.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/seller")
public class SellerControllerImpl implements SellerController {

    @Autowired
    IProductService productService;

    @Autowired
    IOrderService orderService;

    @PostMapping("/addProducts")
    @Override
    public ProductModel addProducts(@RequestBody ProductModel productModel) {
        return productService.addProduct(productModel);
    }

    @GetMapping("/getOrder/{orderId}")
    @Override
    public OrderModel getOrder(@PathVariable Long orderId) {
        return orderService.getOrder(orderId);

    }

    @GetMapping("/updateProduct/{productId}")
    @Override
    public ProductModel updateProduct(@PathVariable Long productId, @RequestBody ProductModel productModel) {
        return productService.updateProduct(productId,productModel);
    }

    @DeleteMapping("/deleteProduuct/{productId}")
    @Override
    public void deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
    }

    @PostMapping("/deliver")
    @Override
    public void deliverOrder(Long orderId) {
      orderService.deliverOrder(orderId);

    }

    @GetMapping("/{productId}")
    @Override
    public ProductModel getProduct(@PathVariable Long productId) {
        return productService.searchProductById(productId);

    }
}
