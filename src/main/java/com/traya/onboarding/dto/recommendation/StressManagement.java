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
public class StressManagement {
    private List<String> techniques;
    private String frequency;
    private String duration;
    private List<String> resources;
}
