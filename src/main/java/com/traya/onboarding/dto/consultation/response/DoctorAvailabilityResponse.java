package com.traya.onboarding.dto.consultation.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DoctorAvailabilityResponse {
    private String doctorId;
    private String doctorName;
    private String specialization;
    private boolean isAvailable;
    private String nextAvailableSlot;
    private LocalDate date;
}
