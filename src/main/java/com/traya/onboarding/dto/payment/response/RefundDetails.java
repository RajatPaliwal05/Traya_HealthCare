package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.enums.RefundStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RefundDetails {
    private RefundStatus status;

    @JsonProperty("refunded_amount")
    private BigDecimal refundedAmount;

    @JsonProperty("refund_count")
    private Integer refundCount;

    @JsonProperty("last_refund_date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime lastRefundDate;

    @JsonProperty("refund_transactions")
    private List<String> refundTransactions;

    @JsonProperty("refundable_amount")
    private BigDecimal refundableAmount;
}
