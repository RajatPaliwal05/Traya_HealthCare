package com.traya.onboarding.dto.payment.response;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReceiptDetails {
    @JsonProperty("receipt_number")
    private String receiptNumber;

    @JsonProperty("receipt_url")
    private String receiptUrl;

    @JsonProperty("receipt_generated_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime receiptGeneratedAt;

    @JsonProperty("receipt_format")
    private String receiptFormat; // pdf, html, json

    @JsonProperty("receipt_language")
    private String receiptLanguage;

    @JsonProperty("receipt_sent_to")
    private List<String> receiptSentTo; // email addresses
}
