package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.dto.user.Address;
import com.traya.onboarding.entity.User;
import com.traya.onboarding.enums.PaymentGateway;
import com.traya.onboarding.enums.PaymentType;
import com.traya.onboarding.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.resource.transaction.spi.TransactionStatus;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDetailsResponse {
    @JsonProperty("transaction_id")
    private String transactionId;

    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("order_id")
    private String orderId;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("transaction_reference")
    private String transactionReference;

    @JsonProperty("gateway_transaction_id")
    private String gatewayTransactionId;

    private TransactionStatus status;

    private TransactionType type;

    private PaymentType method;

    private PaymentGateway gateway;

    @JsonProperty("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    @JsonProperty("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime updatedAt;

    @JsonProperty("completed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime completedAt;

    private User customer;

    @JsonProperty("payment_details")
    private PaymentDetails paymentDetails;

    @JsonProperty("billing_address")
    private Address billingAddress;

    @JsonProperty("fees_breakdown")
    private FeesBreakdown feesBreakdown;

    @JsonProperty("refund_details")
    private RefundDetails refundDetails;

    @JsonProperty("receipt_details")
    private ReceiptDetails receiptDetails;

    @JsonProperty("metadata")
    private Map<String, String> metadata;

}
