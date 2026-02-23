package com.traya.onboarding.dto.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.traya.onboarding.dto.recommendation.Recommendation;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HealthAnalysis {
    private String healthScore;
    private String nutritionalDeficiencies;
    private String hormonalImbalances;
    private String stressLevels;
    private String sleepQuality;
    private String ageRelatedFactors;
    private List<Recommendation> recommendations;
    private String familyHistory; // none, paternal, maternal, both
    private Integer digestionScore;
    private Integer energyLevels;

}
