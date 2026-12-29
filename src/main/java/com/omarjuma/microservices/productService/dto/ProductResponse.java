package com.omarjuma.microservices.productService.dto;

import com.omarjuma.microservices.productService.models.CategoriesEnum;

import java.util.UUID;

public record ProductResponse(
        Long id,
        String name,
        String description,
        Double price,
        UUID merchantId,
        CategoriesEnum category,
        String defaultImage,
        String[] imagesUrl
) {}
