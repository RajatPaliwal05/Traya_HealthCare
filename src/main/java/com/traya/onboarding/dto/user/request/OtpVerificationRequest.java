package com.traya.onboarding.dto.user.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OtpVerificationRequest {
    @NotBlank(message = "Email or phone number is required")
    @Size(max = 255, message = "Email or phone number must not exceed 255 characters")
    private String emailOrPhone;

    @NotBlank(message = "OTP is required")
    @Pattern(regexp = "^[0-9]{6}$", message = "OTP must be a 6-digit number")
    private String otp;

    @NotBlank(message = "Verification type is required")
    @Pattern(regexp = "^(EMAIL|PHONE|PASSWORD_RESET|REGISTRATION)$",
            message = "Verification type must be EMAIL, PHONE, PASSWORD_RESET, or REGISTRATION")
    private String verificationType;
}
