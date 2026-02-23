package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LocationInfo {
    @JsonProperty("clinic_name")
    private String clinicName;

    @JsonProperty("address")
    private String address;

    @JsonProperty("city")
    private String city;

    @JsonProperty("state")
    private String state;

    @JsonProperty("pincode")
    private String pincode;

    @JsonProperty("landmark")
    private String landmark;

    @JsonProperty("directions")
    private String directions;

    @JsonProperty("parking_info")
    private String parkingInfo;

    @JsonProperty("contact_number")
    private String contactNumber;
}
