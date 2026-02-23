package com.traya.onboarding.dto.payment;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.enums.WalletProvider;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

// TODO: Write common Interceptor to handle all args and Getter and Setter
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WalletDetails {
    @JsonProperty("wallet_provider")
    private WalletProvider provider;

    @JsonProperty("wallet_id")
    private String walletId;

    @JsonProperty("wallet_balance_used")
    private BigDecimal walletBalanceUsed;

    @JsonProperty("cashback_earned")
    private BigDecimal cashbackEarned;

    @JsonProperty("loyalty_points_earned")
    private Integer loyaltyPointsEarned;
}
