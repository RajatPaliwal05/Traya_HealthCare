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
public class ConsultationInfo {
    @JsonProperty("consultation_type")
    private String consultationType; // initial, follow_up, emergency

    @JsonProperty("symptoms")
    private List<String> symptoms;

    @JsonProperty("duration_of_symptoms")
    private String durationOfSymptoms;

    @JsonProperty("previous_treatments")
    private List<String> previousTreatments;

    @JsonProperty("consultation_notes")
    private String consultationNotes;

}
