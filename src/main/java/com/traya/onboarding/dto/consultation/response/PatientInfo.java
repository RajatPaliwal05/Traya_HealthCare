package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientInfo {
    @JsonProperty("patient_id")
    private Long patientId;

    @JsonProperty("patient_name")
    private String patientName;

    @JsonProperty("age")
    private Integer age;

    @JsonProperty("gender")
    private String gender;

    @JsonProperty("contact_number")
    private String contactNumber;

    @JsonProperty("email")
    private String email;

    @JsonProperty("emergency_contact")
    private String emergencyContact;

    @JsonProperty("medical_history")
    private List<String> medicalHistory;

    @JsonProperty("allergies")
    private List<String> allergies;

    @JsonProperty("current_medications")
    private List<String> currentMedications;
}
