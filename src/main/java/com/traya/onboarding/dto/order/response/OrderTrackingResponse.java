package com.traya.onboarding.dto.order.response;

import com.traya.onboarding.dto.consultation.response.LocationInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderTrackingResponse {
    private Long orderId;
    private String orderNumber;
    private Long userId;
    private String currentStatus;
    private String statusDescription;
    private LocalDateTime orderDate;
    private LocalDateTime expectedDeliveryDate;
    private LocalDateTime actualDeliveryDate;

    // Shipping Information
    private ShippingDetails shipping;

    // Current Location
    private LocationInfo currentLocation;

    // Delivery Information
    private DeliveryInfo delivery;

}
