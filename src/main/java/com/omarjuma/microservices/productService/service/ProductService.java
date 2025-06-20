package com.omarjuma.microservices.productService.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.omarjuma.microservices.productService.dto.ProductRequest;
import com.omarjuma.microservices.productService.dto.ProductResponse;
import com.omarjuma.microservices.productService.models.Product;
import com.omarjuma.microservices.productService.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse addProduct(ProductRequest productRequest) {
         Product product = Product.builder().name(productRequest.name()).description(productRequest.description()).price(productRequest.price()).build();
         productRepository.save(product);
         log.info("Product {} is saved", product.getId());
         return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice());
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        log.info("Products are fetched successfully");
        return products.stream().map(product -> new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice())).toList();
    }
}
