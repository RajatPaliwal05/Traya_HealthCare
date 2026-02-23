package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.dto.user.Address;
import com.traya.onboarding.entity.User;
import com.traya.onboarding.enums.PaymentType;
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
public class PaymentInitiationResponse {
    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("order_id")
    private String orderId;

    @JsonProperty("merchant_reference")
    private String merchantReference;

    @JsonProperty("initiation_status")
    private String initiationStatus; // initiated, failed, expired, cancelled

    @JsonProperty("payment_status")
    private String paymentStatus; // created, pending, awaiting_payment, processing

    @JsonProperty("initiated_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime initiatedAt;

    @JsonProperty("expires_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime expiresAt;

    @JsonProperty("payment_details")
    private PaymentDetails paymentDetails;

    @JsonProperty("payment_methods")
    private List<PaymentType> paymentMethods;

    @JsonProperty("customer_details")
    private User customerDetails;

    @JsonProperty("billing_details")
    private Address billingDetails;

    @JsonProperty("fee_details")
    private FeesBreakdown feeDetails;

    @JsonProperty("metadata")
    private Map<String, String> metadata;
}
