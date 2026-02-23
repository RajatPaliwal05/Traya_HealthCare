package com.traya.onboarding.dto.order.response;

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
public class OrderSummary {
    private Long orderId;
    private String orderNumber;
    private String status;
    private LocalDateTime orderDate;
    private LocalDateTime expectedDeliveryDate;
    private LocalDateTime deliveredDate;
    private BigDecimal totalAmount;

    // Payment Information
    private String paymentMethod;
    private String paymentStatus;

    // Shipping Information
    private String shippingMethod;
    private String trackingNumber;
    private String shippingStatus;
}
