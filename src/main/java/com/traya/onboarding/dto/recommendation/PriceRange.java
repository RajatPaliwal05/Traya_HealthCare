package com.traya.onboarding.dto.recommendation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PriceRange {
    private double minPrice;
    private double maxPrice;
    private double discountedPrice;
    private Boolean isOnSale;
}
