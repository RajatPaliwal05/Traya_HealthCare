package com.traya.onboarding.dto.user.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.dto.GenericResponse;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserRegistrationResponse extends GenericResponse {

    @JsonProperty("data")
    private UserRegistrationResponseData userRegistrationResponseData;

    @Builder
    public UserRegistrationResponse(String status, String message, int httpCode, String msg, UserRegistrationResponseData userRegistrationResponseData) {
        super(status, message, httpCode, msg);
        this.userRegistrationResponseData = userRegistrationResponseData;
    }
}
