package com.traya.onboarding.dto.consultation.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentRescheduleResponse {
    private String appointmentId;
    private String doctorId;
    private String doctorName;
    private String specialization;
    private String newAppointmentDateTime;
    private String status; // e.g., "Rescheduled", "Failed"
}
