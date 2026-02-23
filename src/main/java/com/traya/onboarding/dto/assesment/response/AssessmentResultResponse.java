package com.traya.onboarding.dto.assesment.response;

import com.traya.onboarding.dto.assesment.HairAnalysis;
import com.traya.onboarding.dto.assesment.LifestyleAnalysis;
import com.traya.onboarding.dto.assesment.ProgressTracking;
import com.traya.onboarding.dto.recommendation.Recommendation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentResultResponse {
    private Long assessmentId;
    private Long userId;
    private String assessmentType;
    private String status;
    private LocalDateTime completedAt;
    private LocalDateTime expiresAt;

    // Assessment Summary
    private AssessmentSummary summary;

    // Hair Analysis Results
    private HairAnalysis hairAnalysis;

    // Lifestyle Analysis
    private LifestyleAnalysis lifestyleAnalysis;

    // Recommendations
    private List<Recommendation> recommendations;

    // Risk Factors
    private List<RiskFactor> riskFactors;

    // Progress Tracking (for follow-up assessments)
    private ProgressTracking progressTracking;

    // Next Steps
    private List<String> nextSteps;
    private String message;
}
