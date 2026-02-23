package com.traya.onboarding.dto.recommendation.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ExerciseRecommendationResponse {
    private String recommendationId;
    private String userId;
    private String recommendationText;
    private String createdAt;
    private String exerciseType;
    private List<String> recommendedExercises;
}
