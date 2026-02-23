package com.traya.onboarding.dto.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentResponse {
    private String assessmentId;
    private String userId;
    private String assessmentType;
    private String assessmentResult;
    private String assessmentDate;
    private Integer completenessPercentage;
    private Integer answeredQuestions;
    private Integer totalQuestions;
    private ProgressTracking progressTracking;
    private HairAnalysis hairAnalysis;
    private ScalpAnalysis scalpAnalysis;
    private LifestyleAnalysis lifestyleAnalysis;
    private HealthAnalysis healthAnalysis;
}
