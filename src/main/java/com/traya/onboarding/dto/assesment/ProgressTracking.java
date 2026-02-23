package com.traya.onboarding.dto.assesment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProgressTracking {
    private Long previousAssessmentId;
    private LocalDateTime previousAssessmentDate;
    private Integer previousScore;
    private Integer currentScore;
    private Integer scoreChange;
    private String progressStatus;
    private List<String> improvements;
    private List<String> concerns;
}
