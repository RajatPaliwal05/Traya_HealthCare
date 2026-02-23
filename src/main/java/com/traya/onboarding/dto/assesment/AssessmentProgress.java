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
public class AssessmentProgress {
    private Integer totalQuestions;
    private Integer answeredQuestions;
    private Integer completenessPercentage;
    private Integer estimatedTimeRemaining;
    private Integer remainingQuestions;
    private String currentSection;
    private List<String> sectionsCompleted;
    private List<String> sectionsRemaining;
    private Double minimumCompletionRequired;
}
