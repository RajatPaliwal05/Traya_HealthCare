package com.traya.onboarding.dto.recommendation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Recommendation {
    private String id;
    private String type;
    private String category;
    private String title;
    private String description;
    private String priority;
    private Integer confidenceScore;
    private List<String> products;
    private List<String> treatments;
    private String timeline;
    private String expectedOutcome;
}
