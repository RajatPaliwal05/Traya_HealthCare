package com.traya.onboarding.dto.order.response;

import com.traya.onboarding.dto.payment.response.PaymentDetails;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreationResponse {
    private Long orderId;
    private String orderNumber;
    private Long userId;
    private String status;
    private LocalDateTime orderDate;
    private LocalDateTime expectedDeliveryDate;

    // Pricing Summary
    private PricingDetails pricing;

    // Payment Information
    private PaymentDetails payment;


}
