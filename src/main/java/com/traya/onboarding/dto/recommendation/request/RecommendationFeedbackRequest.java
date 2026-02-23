package com.traya.onboarding.dto.recommendation.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.Valid;
import javax.validation.constraints.*;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationFeedbackRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Recommendation ID is required")
    private String recommendationId;

    @NotNull(message = "Overall rating is required")
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating cannot exceed 5")
    private Integer overallRating;

    // Product-specific feedback
    @Valid
    private List<ProductFeedback> productFeedbacks;

    // Diet plan feedback
    @Valid
    private DietFeedback dietFeedback;

    // Exercise plan feedback
    @Valid
    private ExerciseFeedback exerciseFeedback;

    // Lifestyle recommendations feedback
    @Valid
    private LifestyleFeedback lifestyleFeedback;

    // General feedback
    @Size(max = 1000, message = "Comments cannot exceed 1000 characters")
    private String comments;

    // Recommendation usefulness
    @NotNull(message = "Usefulness rating is required")
    @Min(value = 1, message = "Usefulness rating must be at least 1")
    @Max(value = 5, message = "Usefulness rating cannot exceed 5")
    private Integer usefulnessRating;

    // Implementation difficulty
    @Min(value = 1, message = "Difficulty rating must be at least 1")
    @Max(value = 5, message = "Difficulty rating cannot exceed 5")
    private Integer difficultyRating;

    // Would recommend to others
    private Boolean wouldRecommendToOthers;

    // Improvement suggestions
    @Size(max = 500, message = "Improvement suggestions cannot exceed 500 characters")
    private String improvementSuggestions;

    // Follow-up preferences
    private Boolean wantsFollowUp = false;
    private String preferredFollowUpMethod;

    // Additional metadata
    private Map<String, Object> additionalData;
}
