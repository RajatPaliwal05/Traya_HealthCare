package com.traya.onboarding.dto.assesment;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOption {
    @NotBlank(message = "Option ID is required")
    @JsonProperty("option_id")
    private String optionId;

    @NotBlank(message = "Option text is required")
    @Size(max = 500, message = "Option text must not exceed 500 characters")
    @JsonProperty("option_text")
    private String optionText;

    @JsonProperty("option_value")
    private String optionValue; // For scoring/weighting purposes

    @JsonProperty("display_order")
    private Integer displayOrder;

    @JsonProperty("is_default")
    private Boolean isDefault;

    @JsonProperty("is_enabled")
    private Boolean isEnabled; // Whether this option is currently active

    @JsonProperty("option_type")
    private String optionType; // text, image, icon, rating_scale

    @JsonProperty("scoring_weight")
    private Double scoringWeight;

}
