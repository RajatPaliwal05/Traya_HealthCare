package com.traya.onboarding.dto.assesment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.dto.NotificationInfo;
import com.traya.onboarding.dto.assesment.AssessmentProgress;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AnswerSubmissionResponse {
    @JsonProperty("submission_id")
    private String submissionId;

    @JsonProperty("assessment_id")
    private Long assessmentId;

    @JsonProperty("question_id")
    private Long questionId;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("submission_status")
    private String submissionStatus; // accepted, rejected, pending_validation, requires_clarification

    @JsonProperty("validation_status")
    private String validationStatus; // valid, invalid, partially_valid, needs_review

    @JsonProperty("submitted_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime submittedAt;

    @JsonProperty("processed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime processedAt;

    @JsonProperty("answer_summary")
    private AnswerSummary answerSummary;

    @JsonProperty("validation_results")
    private ValidationResults validationResults;

    @JsonProperty("assessment_progress")
    private AssessmentProgress assessmentProgress;

    @JsonProperty("recommendations_triggered")
    private List<String> recommendationsTriggered;

    @JsonProperty("notifications")
    private List<NotificationInfo> notifications;

    @JsonProperty("metadata")
    private Map<String, String> metadata;

    public AnswerSubmissionResponse(String s) {
    }
}
