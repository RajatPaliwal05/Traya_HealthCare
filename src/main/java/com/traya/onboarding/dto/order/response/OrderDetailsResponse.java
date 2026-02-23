package com.traya.onboarding.dto.order.response;

import com.traya.onboarding.dto.consultation.response.LocationInfo;
import com.traya.onboarding.dto.payment.response.PaymentDetails;
import com.traya.onboarding.dto.user.Address;
import com.traya.onboarding.entity.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailsResponse {
    private Long orderId;
    private String orderNumber;
    private Long userId;
    private String userEmail;
    private String userName;
    private String status;
    private LocalDateTime orderDate;
    private LocalDateTime expectedDeliveryDate;
    private LocalDateTime deliveredDate;

    // Order Items
    private List<OrderItem> items;

    // Address Information
    private Address shippingAddress;
    private Address billingAddress;

    // Pricing Information
    private PricingDetails pricing;

    // Payment Information
    private PaymentDetails payment;

    // Shipping Information
    private ShippingDetails shipping;

}
