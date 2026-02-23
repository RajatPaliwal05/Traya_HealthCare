package com.traya.onboarding.dto.user.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.traya.onboarding.enums.Gender;
import com.traya.onboarding.enums.HairType;
import com.traya.onboarding.enums.ScalpType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateProfileResponseData {
    private Long userId;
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
    private HairType hairType;
    private ScalpType scalpType;
    private String medicalHistory;
    private String allergies;
    private Boolean hasHairLoss;
    private Integer hairLossDurationMonths;

    private LocalDateTime updatedAt;
    private String message;
}
