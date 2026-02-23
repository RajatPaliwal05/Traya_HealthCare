package com.traya.onboarding.entity;

import com.traya.onboarding.enums.ProductCategory;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
@Setter
@Getter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private ProductCategory category;
    private BigDecimal price;
    private String imageUrl;
    private Boolean isActive = true;

    @ElementCollection
    private List<String> ingredients;

    @ElementCollection
    private List<String> benefits;
}
