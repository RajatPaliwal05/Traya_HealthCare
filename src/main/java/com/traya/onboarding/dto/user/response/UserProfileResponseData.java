package com.traya.onboarding.dto.user.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.traya.onboarding.enums.Gender;
import com.traya.onboarding.enums.HairType;
import com.traya.onboarding.enums.ScalpType;
import com.traya.onboarding.enums.UserStatus;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserProfileResponseData {
    private Long userId;
    private String email;
    private String phoneNumber;
    private Boolean emailVerified;
    private Boolean phoneVerified;
    private UserStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;

    // Profile information
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String profileImageUrl;
    private String address;
    private String city;
    private String state;
    private String country;
    private String zipCode;

    // Hair care specific fields
    private HairType hairType;
    private ScalpType scalpType;
    private String medicalHistory;
    private String allergies;
    private Boolean hasHairLoss;
    private Integer hairLossDurationMonths;

    // Profile completion status
    private Boolean profileComplete;
    private Integer profileCompletionPercentage;
    private String[] missingFields;

    // Timestamps
    private LocalDateTime profileCreatedAt;
    private LocalDateTime profileUpdatedAt;
}
