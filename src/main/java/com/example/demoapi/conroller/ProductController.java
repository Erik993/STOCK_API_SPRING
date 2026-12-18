
package com.example.demoapi.controller;

import com.example.demoapi.model.Product;
import com.example.demoapi.service.ProductService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET /api/v1/products/10001
    @GetMapping("/{productNumber}")
    public ResponseEntity<Product> getProduct(
            @PathVariable String productNumber) {

        Product product = productService.findByProductNumber(productNumber);

        if (product != null) {
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
