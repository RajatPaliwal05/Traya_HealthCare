package com.traya.onboarding.dto.order.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryInfo {
    private String deliveryType;
    private String deliveryInstructions;
    private String recipientName;
    private String recipientPhone;
    private String carrierPhone;
}
