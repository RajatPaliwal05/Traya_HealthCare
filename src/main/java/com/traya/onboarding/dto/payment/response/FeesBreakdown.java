package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FeesBreakdown {
    @JsonProperty("gateway_fee")
    private BigDecimal gatewayFee;

    @JsonProperty("platform_fee")
    private BigDecimal platformFee;

    @JsonProperty("processing_fee")
    private BigDecimal processingFee;

    @JsonProperty("convenience_fee")
    private BigDecimal convenienceFee;

    @JsonProperty("total_fees")
    private BigDecimal totalFees;

}
