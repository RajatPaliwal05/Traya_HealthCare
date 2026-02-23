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
public class AppointmentBookingRequest {
    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Appointment date and time is required")
    @Future(message = "Appointment must be scheduled for a future date")
    private LocalDateTime appointmentDateTime;

    @NotNull(message = "Duration is required")
    @Min(value = 15, message = "Appointment duration must be at least 15 minutes")
    @Max(value = 120, message = "Appointment duration cannot exceed 120 minutes")
    private Integer durationMinutes;

    @NotBlank(message = "Appointment type is required")
    @Pattern(regexp = "^(VIDEO_CALL|PHONE_CALL|IN_PERSON)$",
            message = "Appointment type must be VIDEO_CALL, PHONE_CALL, or IN_PERSON")
    private String appointmentType;

    @Size(max = 500, message = "Notes cannot exceed 500 characters")
    private String notes;

    @Size(max = 1000, message = "Symptoms description cannot exceed 1000 characters")
    private String symptomsDescription;

    // Assessment reference if booking after assessment
    private Long assessmentId;

    // Preferred language for consultation
    @Pattern(regexp = "^(ENGLISH|HINDI|TAMIL|TELUGU|BENGALI|MARATHI|GUJARATI)$",
            message = "Invalid language preference")
    private String preferredLanguage;

    // Emergency consultation flag
    private Boolean isEmergency = false;

    // Follow-up appointment reference
    private Long previousAppointmentId;

    // Payment information
    @NotNull(message = "Consultation fee is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Consultation fee must be greater than 0")
    private BigDecimal consultationFee;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;

    // Contact preferences
    private Boolean sendSmsReminder = true;
    private Boolean sendEmailReminder = true;

    // Special requirements
    private String specialRequirements;
}
