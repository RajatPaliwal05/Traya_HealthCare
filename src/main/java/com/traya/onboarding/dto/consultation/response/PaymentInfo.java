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
public class PaymentInfo {
    @JsonProperty("payment_required")
    private Boolean paymentRequired;

    @JsonProperty("consultation_fee")
    private BigDecimal consultationFee;

    @JsonProperty("platform_fee")
    private BigDecimal platformFee;

    @JsonProperty("total_amount")
    private BigDecimal totalAmount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("payment_status")
    private String paymentStatus; // pending, completed, failed, refunded

    @JsonProperty("payment_method")
    private String paymentMethod;

    @JsonProperty("payment_due_date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime paymentDueDate;

    @JsonProperty("payment_link")
    private String paymentLink;

}
