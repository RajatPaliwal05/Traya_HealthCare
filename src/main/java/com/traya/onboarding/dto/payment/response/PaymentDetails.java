package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDetails {
    @JsonProperty("payment_method_type")
    private String paymentMethodType; // card, bank_account, wallet, upi

    @JsonProperty("payment_instrument")
    private PaymentInstrument paymentInstrument;

}
