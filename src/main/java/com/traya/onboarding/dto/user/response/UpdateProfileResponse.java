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
public class UpdateProfileResponse extends GenericResponse {

    @JsonProperty("data")
    private UpdateProfileResponseData data;

    @Builder
    public UpdateProfileResponse(String status, String message, int httpCode, String msg, UpdateProfileResponseData data) {
        super(status, message, httpCode, msg);
        this.data = data;
    }
}
