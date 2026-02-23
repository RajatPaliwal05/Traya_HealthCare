package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.enums.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RefundDestination {
    @JsonProperty("destination_type")
    private PaymentType destinationType;

    @JsonProperty("account_holder_name")
    private String accountHolderName;

    @JsonProperty("account_number")
    private String accountNumber;

    @JsonProperty("bank_name")
    private String bankName;

    @JsonProperty("ifsc_code")
    private String ifscCode;

    @JsonProperty("upi_id")
    private String upiId;

    @JsonProperty("wallet_id")
    private String walletId;

    @JsonProperty("verification_status")
    private String verificationStatus; // verified, pending, failed
}
