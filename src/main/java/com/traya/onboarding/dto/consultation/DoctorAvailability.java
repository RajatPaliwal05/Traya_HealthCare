package com.traya.onboarding.dto.consultation;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DoctorAvailability {
    private String doctorId;
    private String doctorName;
    private String specialization;
    private String availableDate;
    private String availableTime;
}
