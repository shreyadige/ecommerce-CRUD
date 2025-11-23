package com.ecommerce.controllerImpl;

import com.ecommerce.controller.AdminController;
import com.ecommerce.model.ProductModel;
import com.ecommerce.model.SellerModel;
import com.ecommerce.service.IProductService;
import com.ecommerce.service.ISellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/admin")
public class AdminControllerImpl implements AdminController {

    @Autowired
    IProductService productService;

    @Autowired
    ISellerService sellerService;

    @GetMapping("/search/product/{productId}")
    @Override
    public ProductModel getProducts(@PathVariable Long productId) {
        return productService.getProduct(productId);
    }

    @PostMapping("/addSeller")
    @Override
    public SellerModel addSeller(@RequestBody SellerModel sellerModel) {
        return sellerService.addSeller(sellerModel);

    }

    @GetMapping("/search/seller/{sellerId}")
    @Override
    public SellerModel getSeller(@PathVariable Long sellerID) {
       return sellerService.getSeller(sellerID);

    }

    @PutMapping("/updateSeller/{id}")
    @Override
    public SellerModel updateSeller(@PathVariable Long sellerId, @RequestBody SellerModel sellerModel) {
       return sellerService.updateSeller(sellerId, sellerModel);

    }

    @DeleteMapping("/deleteSeller/{sellerId}")
    @Override
    public void deleteSeller(Long sellerId) {
        sellerService.deleteSeller(sellerId);

    }
}
