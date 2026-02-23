package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.dto.payment.BankDetails;
import com.traya.onboarding.dto.payment.CardDetails;
import com.traya.onboarding.dto.payment.UpiDetails;
import com.traya.onboarding.dto.payment.WalletDetails;
import com.traya.onboarding.enums.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentInstrument {
    private PaymentType type;

    @JsonProperty("card_details")
    private CardDetails cardDetails;

    @JsonProperty("bank_details")
    private BankDetails bankDetails;

    @JsonProperty("upi_details")
    private UpiDetails upiDetails;

    @JsonProperty("wallet_details")
    private WalletDetails walletDetails;
}
