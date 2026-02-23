package com.traya.onboarding.dto.payment;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.enums.CardType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CardDetails {
    private CardType type;

    // TODO : Add and Update the Enum
    @JsonProperty("card_brand")
    private String cardBrand; // visa, mastercard, rupay, amex

    @JsonProperty("last_four_digits")
    private String lastFourDigits;

    @JsonProperty("expiry_month")
    private String expiryMonth;

    @JsonProperty("expiry_year")
    private String expiryYear;

    @JsonProperty("issuer_bank")
    private String issuerBank;

    @JsonProperty("issuer_country")
    private String issuerCountry;

}
