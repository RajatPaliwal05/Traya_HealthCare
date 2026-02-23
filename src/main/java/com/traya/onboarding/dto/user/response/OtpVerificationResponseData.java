package com.traya.onboarding.dto.user.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OtpVerificationResponseData {
    private Boolean verified;
    private String message;
    private String verificationType;
    private String emailOrPhone;
    private LocalDateTime verifiedAt;
    private String nextStep;
}
