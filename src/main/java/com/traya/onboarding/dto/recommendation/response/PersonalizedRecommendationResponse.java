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
public class PersonalizedRecommendationResponse {
        private String recommendationId;
        private String userId;
        private String recommendationText;
        private String recommendationType;
        private String createdAt;
        private List<Product> recommendedProducts;
        private List<String> recommendedRoutines;

}
