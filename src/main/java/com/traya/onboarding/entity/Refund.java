package com.traya.onboarding.entity;

import com.traya.onboarding.enums.RefundReason;
import com.traya.onboarding.enums.RefundStatus;
import com.traya.onboarding.enums.RefundType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "refunds")
public class Refund {
    @Id
    private Long id;
    private String refundId;
    @Column(name = "user_id")
    private Long userId;
    private Long orderId;
    @Column(name = "payment_log_id")
    private Long paymentLogId;

    @Enumerated(EnumType.STRING)
    private RefundReason reason;

    @Enumerated(EnumType.STRING)
    private RefundStatus refundStatus = RefundStatus.REQUESTED;

    private String originalTransactionId;
    private String gatewayRefundId;
    private BigDecimal requestedAmount;
    private BigDecimal processedAmount;
    private BigDecimal refundFee = BigDecimal.ZERO;
    private BigDecimal netRefundAmount;

    @Enumerated(EnumType.STRING)
    private RefundType refundType;

    private LocalDateTime requestedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime rejectedAt;
    private String rejectionReason;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_log_id", insertable = false, updatable = false)
    private PaymentLog paymentLog;

    // TODO: Gateway resquest & response
}
