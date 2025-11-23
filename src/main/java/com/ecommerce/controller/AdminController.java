package com.ecommerce.controller;
import com.ecommerce.model.ProductModel;
import com.ecommerce.model.SellerModel;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;


public interface AdminController {

    ProductModel getProducts(final Long productId);
    SellerModel addSeller(SellerModel sellerModel);
    SellerModel getSeller(final Long sellerId);
    SellerModel updateSeller(final Long sellerId,SellerModel sellerModel);
    void deleteSeller(final Long sellerId);
}
