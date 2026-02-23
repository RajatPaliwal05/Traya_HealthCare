package com.traya.onboarding.dto.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LifestyleAnalysis {
    private Integer stressLevel;
    private String stressImpact;
    private Integer sleepQuality;
    private String dietQuality;
    private String dietImpact;
    private Integer exerciseScore;
    private List<String> lifestyleFactors;
    private List<String> recommendations;
}
