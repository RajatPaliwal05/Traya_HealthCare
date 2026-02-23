package com.traya.onboarding.entity;

import com.traya.onboarding.dto.recommendation.DietPlan;
import com.traya.onboarding.dto.recommendation.ExercisePlan;
import com.traya.onboarding.dto.recommendation.LifestyleRecommendations;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import com.traya.onboarding.dto.recommendation.ProductRecommendation;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "user_recommendations")
@Getter
@Setter
public class UserRecommendation {
    @Id
    private String id;

    @Field("user_id")
    private Long userId;
    private LocalDateTime generatedAt;
    private String modelVersion;
    private Double confidenceScore;

    private List<ProductRecommendation> products;
    private DietPlan dietPlan;
    private ExercisePlan exercisePlan;
    private LifestyleRecommendations lifestyle;

    private Map<String, Object> metadata;
}
