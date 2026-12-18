
package com.example.demoapi.service;

import com.example.demoapi.model.Product;
import com.example.demoapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product findByProductNumber(String productNumber) {
        return productRepository.findById(productNumber).orElse(null);
    }
}
