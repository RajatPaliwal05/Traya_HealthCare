package com.traya.onboarding.dto.order.response;

import com.traya.onboarding.dto.payment.response.PaymentDetails;
import com.traya.onboarding.dto.payment.response.RefundDetails;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCancellationResponse {
    private String orderId;
    private String cancellationStatus;
    private String cancellationReason;
    private PaymentDetails paymentDetails;
    private RefundDetails refundDetails;

}
