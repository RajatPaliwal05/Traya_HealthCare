package com.traya.onboarding.dto.user.request;

import com.traya.onboarding.enums.Gender;
import com.traya.onboarding.enums.HairType;
import com.traya.onboarding.enums.ScalpType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Past;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateProfileRequest {
    @Size(max = 100, message = "First name must not exceed 100 characters")
    private String firstName;

    @Size(max = 100, message = "Last name must not exceed 100 characters")
    private String lastName;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    private Gender gender;

    @Size(max = 500, message = "Profile image URL must not exceed 500 characters")
    private String profileImageUrl;

    @Size(max = 1000, message = "Address must not exceed 1000 characters")
    private String address;

    @Size(max = 100, message = "City must not exceed 100 characters")
    private String city;

    @Size(max = 100, message = "State must not exceed 100 characters")
    private String state;

    @Size(max = 100, message = "Country must not exceed 100 characters")
    private String country;

    @Size(max = 20, message = "ZIP code must not exceed 20 characters")
    private String zipCode;

    // Hair care specific fields
    private HairType hairType;

    private ScalpType scalpType;

    @Size(max = 500, message = "Medical history must not exceed 500 characters")
    private String medicalHistory;

    @Size(max = 500, message = "Allergies must not exceed 500 characters")
    private String allergies;

    private Boolean hasHairLoss;

    @Min(value = 0, message = "Hair loss duration must be non-negative")
    @Max(value = 1200, message = "Hair loss duration must not exceed 1200 months")
    private Integer hairLossDurationMonths;
}
