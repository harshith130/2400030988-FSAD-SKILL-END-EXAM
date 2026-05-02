package com.hospital.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "hospitals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hospital_id")
    private Long hospitalId;

    @NotBlank(message = "Hospital name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(name = "hospital_name", nullable = false, length = 100)
    private String hospitalName;

    @NotBlank(message = "Address is required")
    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @NotBlank(message = "City is required")
    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @NotBlank(message = "State is required")
    @Column(name = "state", nullable = false, length = 50)
    private String state;

    @NotBlank(message = "PIN code is required")
    @Pattern(regexp = "^[0-9]{6}$", message = "PIN code must be 6 digits")
    @Column(name = "pin_code", nullable = false, length = 10)
    private String pinCode;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    @Column(name = "phone_number", nullable = false, length = 15)
    private String phoneNumber;

    @Email(message = "Invalid email format")
    @Column(name = "email", unique = true, length = 100)
    private String email;

    @NotBlank(message = "Hospital type is required")
    @Column(name = "hospital_type", nullable = false, length = 50)
    // e.g., Government, Private, Semi-Government, Charitable
    private String hospitalType;

    @Min(value = 1, message = "Bed count must be at least 1")
    @Column(name = "total_beds")
    private Integer totalBeds;

    @Min(value = 0, message = "Available beds cannot be negative")
    @Column(name = "available_beds")
    private Integer availableBeds;

    @Column(name = "specializations", length = 500)
    private String specializations;  // comma-separated list

    @Column(name = "accreditation", length = 100)
    private String accreditation;  // NABH, JCI, ISO etc.

    @Column(name = "website", length = 200)
    private String website;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "established_year")
    private Integer establishedYear;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
