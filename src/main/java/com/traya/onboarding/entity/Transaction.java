package com.traya.onboarding.entity;

import com.traya.onboarding.enums.TransactionStatus;
import com.traya.onboarding.enums.TransactionType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter
@Setter
public class Transaction {
    @Id
    private String id; // UUID

    @ManyToOne
    private User user;

    @ManyToOne
    private Order order;

    private String paymentGateway;
    private String gatewayTransactionId;
    private BigDecimal amount;
    private String currency;
    private TransactionStatus status;
    private TransactionType type;

    private String paymentMethod;
    private String failureReason;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime completedAt;
}
