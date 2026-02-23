package com.traya.onboarding.dto.payment.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Request DTO for confirming payment transactions
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentConfirmationRequest {
    
    @NotBlank(message = "Transaction ID is required")
    private String transactionId;
    
    @NotBlank(message = "Gateway transaction ID is required")
    private String gatewayTransactionId;
    
    @NotNull(message = "Order ID is required")
    private Long orderId;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;
    
    @NotBlank(message = "Currency is required")
    @Pattern(regexp = "^(INR|USD|EUR|GBP)$", message = "Invalid currency code")
    private String currency;
    
    @NotBlank(message = "Payment status is required")
    @Pattern(regexp = "^(SUCCESS|FAILED|PENDING|CANCELLED)$",
             message = "Invalid payment status")
    private String paymentStatus;
    
    @NotBlank(message = "Payment method is required")
    private String paymentMethod;
    
    @NotBlank(message = "Payment gateway is required")
    private String paymentGateway;
    
    // Gateway specific response data
    private String gatewayResponse;
    private String gatewaySignature;
    private String authorizationCode;
    private String referenceNumber;
    
    // Payment details
    private String cardLast4Digits;
    private String cardType;
    private String bankName;
    private String upiTransactionId;
    
    // Failure information (if applicable)
    private String failureReason;
    private String failureCode;
    private String failureDescription;
    
    // Risk assessment results
    private String riskScore;
    private String fraudCheck;
    
    // Additional gateway metadata
    private Map<String, String> gatewayMetadata;
    
    // Webhook verification
    private String webhookSignature;
    private String webhookTimestamp;
    
    // Customer information
    private String customerEmail;
    private String customerPhone;
    
    // Billing information
    private String billingName;
    private String billingAddress;

}