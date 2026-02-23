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
public class DietFeedback {
    @Min(value = 1, message = "Diet rating must be at least 1")
    @Max(value = 5, message = "Diet rating cannot exceed 5")
    private Integer rating;

    @Pattern(regexp = "^(EASY|MODERATE|DIFFICULT|VERY_DIFFICULT)$",
            message = "Invalid adherence level")
    private String adherenceLevel;

    private Boolean followingCompletely = false;
    private String challengesFaced;
    private String favoriteRecommendations;
    private String leastFavoriteRecommendations;
}
