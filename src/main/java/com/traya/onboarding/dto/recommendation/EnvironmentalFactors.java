package com.traya.onboarding.dto.recommendation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EnvironmentalFactors {
    private String waterQuality;
    private String airQuality;
    private List<String> climateConsiderations;
    private List<String> pollutionProtection;
    private List<String> seasonalAdjustments;
}
