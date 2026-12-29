package com.omarjuma.microservices.productService.dto;

import com.omarjuma.microservices.productService.models.CategoriesEnum;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record ProductRequest(
        @NotBlank
        String name,
        @NotBlank
        String description,
        @NotBlank
        Double price,
        @NotBlank
        UUID merchantId,
        @NotBlank
        CategoriesEnum category,
        @NotBlank
        String defaultImage,
        String[] imagesUrl) {}
