package com.traya.onboarding.entity;

import com.traya.onboarding.enums.AvailabilityStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "availability")
public class Availability {
    @Id
    private Long id;
    @Column(name = "doctor_id")
    private Long doctorId;
    private String dayOfWeek; // e.g., "Monday", "Tuesday"
    private String startTime; // e.g., "09:00"
    private String endTime;   // e.g., "17:00"
    private LocalDateTime availableDate;

    @Enumerated(EnumType.STRING)
    private AvailabilityStatus status = AvailabilityStatus.AVAILABLE;

    private String consultationType;
    private BigDecimal consultationFee;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", insertable = false, updatable = false)
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "blocked_by_user_id", insertable = false, updatable = false)
    private User blockedByUser;
}
