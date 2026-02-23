package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetryDetails {
    private Integer count;

    @JsonProperty("max_retries")
    private Integer maxRetries;

    @JsonProperty("retry_interval_seconds")
    private Integer retryIntervalSeconds;

    @JsonProperty("retry_enabled")
    private Boolean retryEnabled;

    @JsonProperty("retry_deadline")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime retryDeadline;

}
