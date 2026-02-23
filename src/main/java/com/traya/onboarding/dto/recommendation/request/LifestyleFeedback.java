package com.traya.onboarding.dto.recommendation.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LifestyleFeedback {
    @Min(value = 1, message = "Lifestyle rating must be at least 1")
    @Max(value = 5, message = "Lifestyle rating cannot exceed 5")
    private Integer rating;

    private Boolean implementedSleepChanges = false;
    private Boolean implementedStressManagement = false;
    private Boolean implementedHairCareRoutine = false;
    private String mostHelpfulAdvice;
    private String leastHelpfulAdvice;
}
