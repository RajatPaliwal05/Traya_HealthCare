package com.traya.onboarding.dto.assesment.response;

import com.traya.onboarding.enums.Gender;
import com.traya.onboarding.enums.HairType;
import com.traya.onboarding.enums.ScalpType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentSummary {
    private Integer age;
    private Gender gender;
    private HairType hairType;
    private ScalpType scalpType;
    private Boolean hasHairLoss;
    private String hairLossSeverity;
    private Integer hairLossDurationMonths;
    private Integer overallScore;
    private String overallRating;
}
