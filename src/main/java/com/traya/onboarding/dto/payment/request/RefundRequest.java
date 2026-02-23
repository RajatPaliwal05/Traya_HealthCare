package com.traya.onboarding.dto.payment.request;

import com.traya.onboarding.dto.payment.BankDetails;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import javax.validation.constraints.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RefundRequest {
    
    @NotBlank(message = "Transaction ID is required")
    private String transactionId;
    
    @NotNull(message = "Order ID is required")
    private Long orderId;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Refund amount is required")
    @DecimalMin(value = "0.01", message = "Refund amount must be greater than 0")
    private BigDecimal refundAmount;
    
    @NotBlank(message = "Currency is required")
    @Pattern(regexp = "^(INR|USD|EUR|GBP)$", message = "Invalid currency code")
    private String currency;
    
    @NotBlank(message = "Refund reason is required")
    @Size(max = 500, message = "Refund reason cannot exceed 500 characters")
    private String reason;
    
    @NotBlank(message = "Refund reason code is required")
    @Pattern(regexp = "^(CUSTOMER_REQUEST|ORDER_CANCELLED|PRODUCT_DEFECTIVE|DUPLICATE_PAYMENT|FRAUD|OTHER)$",
             message = "Invalid refund reason code")
    private String reasonCode;
    
    @NotBlank(message = "Refund type is required")
    @Pattern(regexp = "^(FULL|PARTIAL)$", message = "Refund type must be FULL or PARTIAL")
    private String refundType;
    
    // Original payment details
    @NotBlank(message = "Original payment method is required")
    private String originalPaymentMethod;
    
    @NotBlank(message = "Payment gateway is required")
    private String paymentGateway;
    
    private String gatewayTransactionId;
    
    // Refund processing details
    @Pattern(regexp = "^(ORIGINAL_PAYMENT_METHOD|BANK_TRANSFER|WALLET|CASH)$",
             message = "Invalid refund method")
    private String refundMethod = "ORIGINAL_PAYMENT_METHOD";
    
    // Bank details (if refund method is BANK_TRANSFER)
    private BankDetails bankDetails;
    
    // Processing preferences
    private Boolean expediteRefund = false;
    private String processingNotes;
    
    // Customer communication
    private Boolean notifyCustomer = true;
    private String customerEmail;
    private String customerPhone;
    
    // Administrative details
    private String initiatedBy; // CUSTOMER, ADMIN, SYSTEM
    private String adminUserId;
    private String approvalRequired;
    
    // Additional charges
    private BigDecimal processingFee;
    private BigDecimal netRefundAmount;
}