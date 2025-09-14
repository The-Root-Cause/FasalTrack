package com.therootcause.fasaltrack.server.entity;

import com.therootcause.fasaltrack.server.validation.ValidUserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

/**
 * User entity that maps to the 'users' table.
 * Includes role-based validation rules via @ValidUserRole.
 */

@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"aadhar_no"}),
                @UniqueConstraint(columnNames = {"phone_no"})
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ValidUserRole
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    @Column(length = 50, nullable = false)
    private String name;

    @Size(min = 12, max = 12, message = "Aadhaar number must be 12 digits")
    @Pattern(regexp = "\\d{12}", message = "Aadhaar number must contain only digits")
    @Column(name = "aadhar_no", length = 12, unique = true)
    private String aadhaarNo;

    @NotBlank(message = "Phone number cannot be empty")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian phone number")
    @Column(name = "phone_no", length = 15, unique = true, nullable = false)
    private String phoneNo;

    @NotBlank(message = "Address cannot be empty")
    @Size(max = 100, message = "Address cannot exceed 100 characters")
    @Column(length = 100, nullable = false)
    private String address;

    @Size(max = 50, message = "Village name cannot exceed 50 characters")
    @Column(length = 50)
    private String village;

    @Size(max = 50, message = "District name cannot exceed 50 characters")
    @Column(length = 50)
    private String district;

    @Size(max = 50, message = "State name cannot exceed 50 characters")
    @Column(length = 50)
    private String state;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private Role role;

    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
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

    public enum Role {
        FARMER,
        COMPANY,
        CONSUMER
    }
}
