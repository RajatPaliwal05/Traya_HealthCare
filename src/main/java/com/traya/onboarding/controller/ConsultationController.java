package com.traya.onboarding.controller;

import com.traya.onboarding.dto.consultation.request.AppointmentBookingRequest;
import com.traya.onboarding.dto.consultation.request.RescheduleRequest;
import com.traya.onboarding.dto.consultation.response.AppointmentBookingResponse;
import com.traya.onboarding.dto.consultation.response.AppointmentRescheduleResponse;
import com.traya.onboarding.dto.consultation.response.DoctorAvailabilityResponse;
import com.traya.onboarding.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/consultations")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    @GetMapping("/doctors/{doctorId}/availability")
    public ResponseEntity<DoctorAvailabilityResponse> getDoctorAvailability(@PathVariable Long doctorId,
                                                                            @RequestParam LocalDate date){
        try {
            var response = consultationService.getDoctorAvailability(String.valueOf(doctorId), date);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
                throw new RuntimeException("Failed to fetch doctor availability: " + e.getMessage());
        }

    }

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentBookingResponse> bookAppointment(@Valid @RequestBody AppointmentBookingRequest request){
        try {
            var response = consultationService.bookAppointment(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to book appointment: " + e.getMessage());
        }
    }

    @PutMapping("/appointments/{appointmentId}/reschedule")
    public ResponseEntity<AppointmentRescheduleResponse> rescheduleAppointment(@PathVariable Long appointmentId,
                                                                               @Valid @RequestBody RescheduleRequest request){
        try {
            var response = consultationService.rescheduleAppointment(appointmentId, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to reschedule appointment: " + e.getMessage());
        }
    }

    @DeleteMapping("/appointments/{appointmentId}")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long appointmentId){
        try {
            consultationService.cancelAppointment(appointmentId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to cancel appointment: " + e.getMessage());
        }
    }
}
