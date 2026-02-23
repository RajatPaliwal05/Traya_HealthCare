package com.traya.onboarding.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ScalpAnalysisResult {
    private String scalpCondition;
    private String scalpSensitivity;
    private String scalpOiliness;
    private String scalpDryness;
    private String scalpDandruff;

    // TODO: Get scalp analysis results from AI and add them to this class
}
