package com.traya.onboarding.dto.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Map;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HairAnalysis {
    private String hairCondition;
    private String scalpCondition;
    private String hairDensity;
    private String hairStrength;
    private List<String> identifiedIssues;
    private Map<String, Object> analysisData;
    private String hairLossStage;
    private String hairLossPattern; // male_pattern, female_pattern
}
