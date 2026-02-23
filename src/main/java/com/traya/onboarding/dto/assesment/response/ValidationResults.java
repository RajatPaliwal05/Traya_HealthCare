package com.traya.onboarding.dto.assesment.response;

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
public class ValidationResults {

    @JsonProperty("is_valid")
    private Boolean isValid;

    @JsonProperty("data_quality_score")
    private Double dataQualityScore; // 0.0 to 1.0

    @JsonProperty("completeness_score")
    private Double completenessScore; // 0.0 to 1.0

    @JsonProperty("validation_notes")
    private List<String> validationNotes;
}
