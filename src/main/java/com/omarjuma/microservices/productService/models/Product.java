package com.omarjuma.microservices.productService.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double price;
    private UUID merchantId;
    private Enum<CategoriesEnum> category;
    private String defaultImage;
    private String[] imagesUrl;
    private Instant createdAt;
    private Instant updatedAt;
}