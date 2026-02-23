package com.traya.onboarding.dto.recommendation.response;

import com.traya.onboarding.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomKitResponse {
    private String kitId;
    private String kitName;
    private String description;
    private String userId;
    private List<Product> products;
}
