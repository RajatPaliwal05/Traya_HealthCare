package com.traya.onboarding.entity;

import com.traya.onboarding.enums.PaymentGateway;
import com.traya.onboarding.enums.PaymentStatus;
import com.traya.onboarding.enums.PaymentType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "payment_logs")
public class PaymentLog {
    @Id
    private Long id;
    @Column(name = "user_id")
    private Long userId;
    private String gatewayTransactionId;
    private String transactionId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    private PaymentType paymentType;

    @Enumerated(EnumType.STRING)
    private PaymentGateway paymentGateway;

    private BigDecimal amount;
    private BigDecimal gatewayFee;
    private BigDecimal discountAmount;
    private BigDecimal netAmount;
    private LocalDateTime paymentInitiatedAt;
    private LocalDateTime paymentCompletedAt;
    private Integer retryCount = 0;
    private Boolean isRefunded = false;
    private BigDecimal refundedAmount = BigDecimal.ZERO;
    private LocalDateTime refundedAt;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    // TODO: Webhook related fields (e.g., webhookReceivedAt, webhookStatus)
}
