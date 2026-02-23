package com.traya.onboarding.dto.assesment.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AnswerSubmissionRequest {
    @NotNull(message = "Assessment ID is required")
    private Long assessmentId;

    @NotNull(message = "Question ID is required")
    private Long questionId;

    // For single/multiple choice questions
    private List<Long> selectedOptions;

    // For text-based questions
    @Size(max = 1000, message = "Text answer cannot exceed 1000 characters")
    private String textAnswer;

    // For image upload questions
    private List<String> imageUrls;

    // For scale-based questions (1-10 rating)
    @Min(value = 1, message = "Scale value must be at least 1")
    @Max(value = 10, message = "Scale value cannot exceed 10")
    private Integer scaleValue;

    // Additional metadata
    private String comments;

    @Min(value = 0, message = "Time spent cannot be negative")
    private Integer timeSpentSeconds;
}
