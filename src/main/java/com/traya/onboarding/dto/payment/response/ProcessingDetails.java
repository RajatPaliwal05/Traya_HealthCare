package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProcessingDetails {
    @JsonProperty("processing_stage")
    private String processingStage; // validation, approval, gateway_processing, bank_processing, completion

    @JsonProperty("processing_attempts")
    private Integer processingAttempts;

    @JsonProperty("last_processing_attempt")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime lastProcessingAttempt;

    @JsonProperty("next_retry_attempt")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime nextRetryAttempt;

    @JsonProperty("processing_notes")
    private List<String> processingNotes;

    @JsonProperty("gateway_response")
    private Map<String, String> gatewayResponse;

    @JsonProperty("bank_response")
    private Map<String, String> bankResponse;

    @JsonProperty("processing_fee_charged")
    private BigDecimal processingFeeCharged;

    @JsonProperty("expedited_processing")
    private Boolean expeditedProcessing;

    @JsonProperty("processing_priority")
    private String processingPriority; // low, normal, high, urgent
}
