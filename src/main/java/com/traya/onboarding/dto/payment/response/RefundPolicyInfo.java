package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RefundPolicyInfo {
    private String policyVersion;

    @JsonProperty("applicable_terms")
    private List<String> applicableTerms;

    @JsonProperty("refund_window")
    private String refundWindow; // 7_days, 14_days, 30_days, no_limit

    @JsonProperty("conditions_met")
    private List<String> conditionsMet;

    @JsonProperty("conditions_not_met")
    private List<String> conditionsNotMet;

    @JsonProperty("policy_exceptions")
    private List<String> policyExceptions;

    @JsonProperty("policy_url")
    private String policyUrl;
}
