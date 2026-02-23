package com.traya.onboarding.dto.recommendation;

import com.traya.onboarding.enums.ProductCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRecommendation {
    private String productId;
    private String productName;
    private String productDescription;
    private String productImageUrl;
    private double price;
    private ProductCategory category;
    private String usageFrequency;
    private String availability;
    private Double rating;
    private Integer reviewsCount;
    private PriceRange priceRange;
}
