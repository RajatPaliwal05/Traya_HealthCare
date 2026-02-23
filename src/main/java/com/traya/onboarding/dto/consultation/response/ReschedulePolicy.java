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
public class ReschedulePolicy {
    @JsonProperty("reschedule_allowed")
    private Boolean rescheduleAllowed;

    @JsonProperty("free_reschedule_hours")
    private Integer freeRescheduleHours;

    @JsonProperty("reschedule_fee")
    private BigDecimal rescheduleFee;

    @JsonProperty("max_reschedules")
    private Integer maxReschedules;

    @JsonProperty("reschedules_used")
    private Integer reschedulesUsed;

    @JsonProperty("policy_details")
    private String policyDetails;

    @JsonProperty("reschedule_deadline")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime rescheduleDeadline;
}
