package com.traya.onboarding.entity;

import com.traya.onboarding.dto.recommendation.request.DietFeedback;
import com.traya.onboarding.dto.recommendation.request.ExerciseFeedback;
import com.traya.onboarding.dto.recommendation.request.LifestyleFeedback;
import com.traya.onboarding.dto.recommendation.request.ProductFeedback;
import com.traya.onboarding.enums.FeedbackType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Getter
@Setter
@Document(collection = "recommendation_feedback")
public class RecommendationFeedback {
    @Id
    private String id;
    private String recommendationId;
    @Field("user_id")
    private Long userId;
    private Integer rating; // 1 to 5
    private String comments;
    private FeedbackType feedbackType;
    private List<ProductFeedback> productFeedback;
    private ExerciseFeedback exerciseFeedback;
    private DietFeedback dietFeedback;
    private LifestyleFeedback lifestyleFeedback;

}
