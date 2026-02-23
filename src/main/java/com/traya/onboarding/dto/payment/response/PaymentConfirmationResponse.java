package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.dto.NotificationInfo;
import com.traya.onboarding.enums.ConfirmationStatus;
import com.traya.onboarding.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentConfirmationResponse {
    @JsonProperty("confirmation_id")
    private String confirmationId;

    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("transaction_id")
    private String transactionId;

    @JsonProperty("order_id")
    private String orderId;

    private ConfirmationStatus confirmationStatus;

    private PaymentStatus paymentStatus;

    @JsonProperty("processed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime processedAt;

    @JsonProperty("payment_details")
    private PaymentDetails paymentDetails;

    @JsonProperty("receipt_details")
    private ReceiptDetails receiptDetails;

    @JsonProperty("failure_details")
    private FailureDetails failureDetails;

    @JsonProperty("retry_details")
    private RetryDetails retryDetails;

    @JsonProperty("customer_communication")
    private NotificationInfo customerCommunication;

    @JsonProperty("metadata")
    private Map<String, String> metadata;
}
