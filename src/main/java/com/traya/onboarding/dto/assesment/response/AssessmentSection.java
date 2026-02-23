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
public class AssessmentSection {
    private String sectionId;
    private String title;
    private String description;
    private Integer questionCount;
    private Integer estimatedMinutes;
    private Boolean isRequired;
    private Integer order;
}
