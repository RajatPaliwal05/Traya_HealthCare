package com.traya.onboarding.dto.assesment.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentStartResponse {
    private Long assessmentId;
    private String assessmentType;
    private String status;
    private Long userId;
    private LocalDateTime startedAt;
    private LocalDateTime expiresAt;
    private Integer totalQuestions;
    private Integer estimatedMinutes;
    private List<AssessmentSection> sections;
    private String nextStep;
    private String message;

    public AssessmentStartResponse(Long assessmentId, String s) {
    }
}
