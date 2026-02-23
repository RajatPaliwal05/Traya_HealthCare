package com.traya.onboarding.dto.assesment.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RiskFactor {
    private String factor;
    private String severity;
    private String description;
    private String impact;
    private List<String> mitigation;
}
