package com.traya.onboarding.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.traya.onboarding.dto.consultation.DoctorAvailability;

import java.util.List;

@Entity
@Table(name = "doctors")
@Getter
@Setter
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private String profileImageUrl;
    private Double rating;
    private Integer totalConsultations;
    private Boolean isActive = true;

    @OneToMany(mappedBy = "doctor")
    private List<Availability> availabilities;
}
