package com.traya.onboarding.dto.payment.response;

import com.traya.onboarding.enums.PaymentFailureCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FailureDetails {
    private String reason;
    private String code;
    private String message;
    private PaymentFailureCategory category;
}
