package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.traya.onboarding.entity.Doctor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentBookingResponse {
    @JsonProperty("booking_id")
    private String bookingId;

    @JsonProperty("appointment_id")
    private Long appointmentId;

    @JsonProperty("booking_reference")
    private String bookingReference;

    @JsonProperty("booking_status")
    private String bookingStatus; // confirmed, pending_payment, pending_confirmation, failed

    @JsonProperty("confirmation_number")
    private String confirmationNumber;

    @JsonProperty("booked_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime bookedAt;

    @JsonProperty("appointment_details")
    private AppointmentDetails appointmentDetails;

    @JsonProperty("doctor_info")
    private Doctor doctorInfo;

    @JsonProperty("patient_info")
    private PatientInfo patientInfo;

    @JsonProperty("consultation_info")
    private ConsultationInfo consultationInfo;

    @JsonProperty("payment_info")
    private PaymentInfo paymentInfo;

    @JsonProperty("meeting_info")
    private MeetingInfo meetingInfo;

    @JsonProperty("cancellation_policy")
    private CancellationPolicy cancellationPolicy;

    @JsonProperty("reschedule_policy")
    private ReschedulePolicy reschedulePolicy;

    @JsonProperty("notifications")
    private NotificationSettings notificationSettings;

    @JsonProperty("metadata")
    private Map<String, String> metadata;
}
