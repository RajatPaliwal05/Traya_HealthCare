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
public class ProductFeedback {
    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Product rating is required")
    @Min(value = 1, message = "Product rating must be at least 1")
    @Max(value = 5, message = "Product rating cannot exceed 5")
    private Integer rating;

    @Pattern(regexp = "^(VERY_HELPFUL|HELPFUL|NEUTRAL|NOT_HELPFUL|HARMFUL)$",
            message = "Invalid effectiveness rating")
    private String effectiveness;

    @Pattern(regexp = "^(USING|PLANNING_TO_USE|NOT_USING|DISCONTINUED)$",
            message = "Invalid usage status")
    private String usageStatus;

    @Size(max = 500, message = "Product comments cannot exceed 500 characters")
    private String comments;

    // Side effects if any
    private Boolean experiencedSideEffects = false;
    private String sideEffectsDescription;
}
