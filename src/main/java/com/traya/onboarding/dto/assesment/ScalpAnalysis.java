package com.traya.onboarding.dto.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ScalpAnalysis {
    private String scalpCondition;
    private String scalpSensitivity;
    private String scalpOiliness;
    private String scalpDryness;
    private String dandruffLevel;
    private String follicleHealth;
}
