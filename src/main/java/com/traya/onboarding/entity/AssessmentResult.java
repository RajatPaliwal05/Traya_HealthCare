package com.traya.onboarding.entity;

import com.traya.onboarding.dto.assesment.HairAnalysis;
import com.traya.onboarding.dto.assesment.LifestyleAnalysis;
import com.traya.onboarding.dto.assesment.ScalpAnalysis;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@Document(collection = "assessment_results")
public class AssessmentResult {
    @Id
    private String id;

    @Field("assessment_id")
    private Long assessmentId;

    @Field("user_id")
    private Long userId;

    @Field("completed_at")
    private LocalDateTime completedAt;

    @Field("overall_score")
    private Double overallScore;

    @Field("category_scores")
    private Map<String, Double> categoryScores;

    @Field("hair_analysis")
    private HairAnalysis hairAnalysis;

    @Field("scalp_analysis")
    private ScalpAnalysis scalpAnalysis;

    @Field("lifestyle_analysis")
    private LifestyleAnalysis lifestyleAnalysis;

    @Field("recommendations_generated")
    private Boolean recommendationsGenerated = false;

    @Field("model_version")
    private String modelVersion;
}
