package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CancellationPolicy {
    @JsonProperty("cancellation_allowed")
    private Boolean cancellationAllowed;

    @JsonProperty("free_cancellation_hours")
    private Integer freeCancellationHours;

    @JsonProperty("cancellation_fee")
    private BigDecimal cancellationFee;

    @JsonProperty("refund_percentage")
    private Double refundPercentage;

    @JsonProperty("policy_details")
    private String policyDetails;

    @JsonProperty("cancellation_deadline")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime cancellationDeadline;
}
