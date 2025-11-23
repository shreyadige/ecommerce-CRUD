package com.ecommerce.service;


import com.ecommerce.model.ProductModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface IProductService {

   ProductModel searchProductById(Long productId);
    ProductModel addProduct(ProductModel productModel);

    ProductModel updateProduct(Long productId, ProductModel productModel);

   void deleteProduct(Long productId);

   List<ProductModel> searchProductByName(String productName);

    ProductModel getProduct(Long productId);
}
