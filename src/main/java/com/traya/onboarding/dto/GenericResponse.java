package com.traya.onboarding.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse {
    @JsonProperty("status")
    private String status;

    @JsonProperty("msg")
    private String msg;

    @JsonProperty("httpCode")
    private int httpCode;

    @JsonProperty("message")
    private String message;
}
