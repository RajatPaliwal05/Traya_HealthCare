package com.traya.onboarding.dto.payment.request;

import com.traya.onboarding.dto.user.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Request DTO for initiating payment transactions
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentInitiationRequest {
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotNull(message = "Order ID is required")
    private Long orderId;
    
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    @DecimalMax(value = "999999.99", message = "Amount cannot exceed 999999.99")
    private BigDecimal amount;
    
    @NotBlank(message = "Currency is required")
    @Pattern(regexp = "^(INR|USD|EUR|GBP)$", message = "Invalid currency code")
    private String currency;
    
    @NotBlank(message = "Payment method is required")
    @Pattern(regexp = "^(CREDIT_CARD|DEBIT_CARD|UPI|NET_BANKING|WALLET|COD)$",
             message = "Invalid payment method")
    private String paymentMethod;
    
    @NotBlank(message = "Payment gateway is required")
    @Pattern(regexp = "^(RAZORPAY|STRIPE|PAYU|PAYPAL)$",
             message = "Invalid payment gateway")
    private String paymentGateway;
    
    // Customer information
    @NotBlank(message = "Customer name is required")
    @Size(max = 100, message = "Customer name cannot exceed 100 characters")
    private String customerName;
    
    @NotBlank(message = "Customer email is required")
    @Email(message = "Invalid email format")
    private String customerEmail;
    
    @NotBlank(message = "Customer phone is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number format")
    private String customerPhone;
    
    // Payment details
    private String description;
    
    // Callback URLs
    @NotBlank(message = "Success URL is required")
    private String successUrl;
    
    @NotBlank(message = "Failure URL is required")
    private String failureUrl;
    
    @NotBlank(message = "Cancel URL is required")
    private String cancelUrl;
    
    // Additional payment options
    private Boolean savePaymentMethod = false;
    private String preferredBank;
    private String cardType; // VISA, MASTERCARD, AMEX, etc.
    
    // Billing address
    private Address billingAddress;
    
    // Subscription related (if applicable)
    private Boolean isSubscriptionPayment = false;
    private Long subscriptionId;
    
    // Promotional codes
    private String couponCode;
    private BigDecimal discountAmount;
    
    // Risk assessment
    private String ipAddress;
    private String userAgent;
    private String deviceFingerprint;
    
    // Additional metadata
    private Map<String, String> metadata;
    
}