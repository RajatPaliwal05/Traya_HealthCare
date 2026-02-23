package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.enums.RefundMethod;
import com.traya.onboarding.enums.RefundReason;
import com.traya.onboarding.enums.RefundStatus;
import com.traya.onboarding.enums.RefundType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import com.traya.onboarding.dto.NotificationInfo;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RefundResponse {
    @JsonProperty("refund_id")
    private String refundId;

    @JsonProperty("original_payment_id")
    private String originalPaymentId;

    @JsonProperty("original_transaction_id")
    private String originalTransactionId;

    @JsonProperty("order_id")
    private String orderId;

    @JsonProperty("user_id")
    private Long userId;

    private RefundStatus status;

    private RefundType type;

    private RefundReason reason;

    private RefundMethod method;

    @JsonProperty("original_amount")
    private BigDecimal originalAmount;

    @JsonProperty("refund_amount")
    private BigDecimal refundAmount;

    @JsonProperty("processing_fee")
    private BigDecimal processingFee;

    @JsonProperty("deduction_amount")
    private BigDecimal deductionAmount;

    @JsonProperty("final_refund_amount")
    private BigDecimal finalRefundAmount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("initiated_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime initiatedAt;

    @JsonProperty("approved_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime approvedAt;

    @JsonProperty("processed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime processedAt;

    @JsonProperty("completed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime completedAt;

    @JsonProperty("expected_completion_date")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime expectedCompletionDate;

    @JsonProperty("gateway_refund_id")
    private String gatewayRefundId;

    @JsonProperty("gateway_reference")
    private String gatewayReference;

    @JsonProperty("bank_reference")
    private String bankReference;

    @JsonProperty("original_payment_details")
    private PaymentInstrument originalPaymentDetails;

    @JsonProperty("refund_destination")
    private RefundDestination refundDestination;

    @JsonProperty("approval_status")
    private String approvalStatus;

    @JsonProperty("processing_details")
    private ProcessingDetails processingDetails;

    @JsonProperty("timeline")
    private List<TimelineEvent> timeline;

    @JsonProperty("notifications")
    private List<NotificationInfo> notifications;

    @JsonProperty("refund_policy_info")
    private RefundPolicyInfo refundPolicyInfo;

    @JsonProperty("metadata")
    private Map<String, String> metadata;
}
