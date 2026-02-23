package com.traya.onboarding.entity;

import com.traya.onboarding.enums.Gender;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
public class UserProfile {
    @Id
    private Long userId;

    @OneToOne
    @MapsId
    private User user;

    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String profileImageUrl;
    private String address;
    private String city;
    private String state;
    private String country;
    private String zipCode;

    public UserProfile(User user) {
        this.user = user;
        this.userId = user.getId();
    }
}
