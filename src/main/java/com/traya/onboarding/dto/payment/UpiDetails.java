package com.traya.onboarding.dto.payment;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpiDetails {

    @JsonProperty("upi_id")
    private String upiId;

    @JsonProperty("payer_vpa")
    private String payerVpa;

    @JsonProperty("payer_name")
    private String payerName;

    @JsonProperty("psp_name")
    private String pspName;

    @JsonProperty("transaction_note")
    private String transactionNote;
}
