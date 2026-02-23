package com.traya.onboarding.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HairImageAnalysisResult {
    private String hairType;
    private String hairColor;
    private String scalpCondition;

    // TODO: Get scalp, hair, and skin analysis results from AI and add them to this class
}
