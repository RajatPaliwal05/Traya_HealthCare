package com.traya.onboarding.dto.ai;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HairHealthScore {
    private int hairHealthScore;
    private String healthCategory;
    private List<String> keyIssues;

    // TODO: Calculate hair health score based on AI analysis results and add it to this class
}
