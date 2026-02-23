package com.traya.onboarding.dto.assesment.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StartAssessmentRequest {
    private String userId;
    private String assessmentType;
}
