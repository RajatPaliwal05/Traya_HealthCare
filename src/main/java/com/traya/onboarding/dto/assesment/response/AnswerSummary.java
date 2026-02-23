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
public class AnswerSummary {
    @JsonProperty("question_text")
    private String questionText;

    @JsonProperty("question_type")
    private String questionType; // single_choice, multiple_choice, text, scale, image_upload

    @JsonProperty("answer_provided")
    private String answerProvided; // formatted summary of the answer

    @JsonProperty("answer_options_selected")
    private List<String> answerOptionsSelected;

    @JsonProperty("text_response")
    private String textResponse;

    @JsonProperty("scale_value")
    private Integer scaleValue;

    @JsonProperty("image_urls")
    private List<String> imageUrls;

    @JsonProperty("confidence_level")
    private String confidenceLevel; // high, medium, low

    @JsonProperty("response_time_seconds")
    private Integer responseTimeSeconds;

    @JsonProperty("answer_completeness")
    private String answerCompleteness; // complete, partial, incomplete
}
