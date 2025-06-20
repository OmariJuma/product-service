package com.omarjuma.microservices.productService.dto;

public record ProductResponse(
        Long id,
        String name,
        String description,
        Double price
) {


}
