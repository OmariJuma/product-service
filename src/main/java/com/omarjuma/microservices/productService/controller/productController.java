package com.omarjuma.microservices.productService.controller;

import com.omarjuma.microservices.productService.dto.ProductRequest;
import com.omarjuma.microservices.productService.dto.RequestResponse;
import com.omarjuma.microservices.productService.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/products")
public class productController {
    private final ProductService productService;

    public productController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<RequestResponse> createProduct(@RequestBody ProductRequest productRequest) {
        RequestResponse response = new RequestResponse(201,"success",productService.addProduct(productRequest), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(response) ;
    }

    @GetMapping
    public ResponseEntity<RequestResponse> getAllProducts() {
        RequestResponse response = new RequestResponse(200,"success",productService.getAllProducts(), LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.OK).body(response) ;

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RequestResponse> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        RequestResponse response = new RequestResponse(200,"success",null, LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
