package com.traya.onboarding.dto.consultation.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RescheduleRequest {
    @NotNull(message = "New appointment date and time is required")
    @Future(message = "New appointment must be scheduled for a future date")
    private LocalDateTime newAppointmentDateTime;

    @NotNull(message = "Duration is required")
    @Min(value = 15, message = "Appointment duration must be at least 15 minutes")
    @Max(value = 120, message = "Appointment duration cannot exceed 120 minutes")
    private Integer durationMinutes;

    @NotBlank(message = "Reason for rescheduling is required")
    @Size(max = 500, message = "Reason cannot exceed 500 characters")
    private String reason;

    @Pattern(regexp = "^(PATIENT_REQUEST|DOCTOR_UNAVAILABLE|EMERGENCY|TECHNICAL_ISSUE|OTHER)$",
            message = "Invalid reschedule reason code")
    private String reasonCode;

    // Optional new appointment type if changing
    @Pattern(regexp = "^(VIDEO_CALL|PHONE_CALL|IN_PERSON)$",
            message = "Appointment type must be VIDEO_CALL, PHONE_CALL, or IN_PERSON")
    private String newAppointmentType;

    // Additional notes for the rescheduled appointment
    @Size(max = 500, message = "Notes cannot exceed 500 characters")
    private String notes;

    // Notification preferences
    private Boolean sendSmsNotification = true;
    private Boolean sendEmailNotification = true;

    // Reschedule fee acceptance (if applicable)
    private Boolean acceptRescheduleFee = false;

    // Priority level for rescheduling
    @Pattern(regexp = "^(LOW|MEDIUM|HIGH|URGENT)$",
            message = "Invalid priority level")
    private String priority = "MEDIUM";

    // Preferred time slots if flexible
    private LocalDateTime alternativeDateTime1;
    private LocalDateTime alternativeDateTime2;
    private LocalDateTime alternativeDateTime3;

}
