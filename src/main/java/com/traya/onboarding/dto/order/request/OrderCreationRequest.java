package com.traya.onboarding.dto.order.request;

import com.traya.onboarding.dto.user.Address;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreationRequest {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotEmpty(message = "Order items cannot be empty")
    @Valid
    private List<OrderItemRequest> items;

    @NotNull(message = "Shipping address is required")
    @Valid
    private Address shippingAddress;

    @Valid
    private Address billingAddress;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;

    private String couponCode;

    private String specialInstructions;

    private Boolean giftWrap = false;

    private String giftMessage;

    private Boolean subscriptionOrder = false;

    private Long subscriptionId;
}
