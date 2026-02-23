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
public class LifestyleRecommendations {
    private SleepHygiene sleepHygiene;
    private StressManagement stressManagement;
    private EnvironmentalFactors environmentalFactors;
    private List<String> habitsToAvoid;
    private List<String> habitsToAdopt;
}
