package com.ecommerce.serviceImpl;

import com.ecommerce.model.ProductModel;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.IProductService;
import com.ecommerce.validation.EcommerseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    ProductRepository productRepository;

    @Override
    public ProductModel searchProductById(Long productId) {
        Optional<ProductModel> product = productRepository.findById(productId);
        if (product.isEmpty()) {
            throw new IllegalArgumentException("Product not found with ID: " + productId);
        }
        return product.get();
    }

    @Override
    public ProductModel addProduct(ProductModel productModel) {
        return productRepository.save(productModel);
    }

    @Override
    public ProductModel updateProduct(Long productId, ProductModel productModel) {
        Optional<ProductModel> product = productRepository.findById(productId);
        ProductModel updatedProductModel = null;
        if (product.isPresent()) {
            updatedProductModel = product.get();
            updatedProductModel.setDescription(productModel.getDescription());
            updatedProductModel.setName(productModel.getName());
            updatedProductModel.setPrice(productModel.getPrice());
            updatedProductModel.setWeight(productModel.getWeight());
            updatedProductModel.setTotalQuantity(productModel.getTotalQuantity());
            return productRepository.save(updatedProductModel);
        } else
            return productRepository.save(productModel);
    }

    @Override
    public void deleteProduct(Long productId) {
        ProductModel product = productRepository.findById(productId)
                .orElseThrow(() -> EcommerseException.throwException("Product not found with ID: " + productId, 500, 500));
        productRepository.delete(product);

    }

    @Override
    public List<ProductModel> searchProductByName(String productName) {
        List<ProductModel> byProductName = productRepository.findByProductNameLike(productName);
        if (byProductName.isEmpty())
            throw EcommerseException.throwException("Product not found with name: " + productName, 500, 500);
        else
            return byProductName;
    }

    @Override
    public ProductModel getProduct(Long productId) {
        return productRepository.findById(productId).orElseThrow(() -> EcommerseException.throwException("Product not found with ID: " + productId, 500, 500));
    }


}
