package com.talentlink.auth.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String role; // CANDIDATE, RECRUITER, ADMIN

    @Column(nullable = false)
    private boolean enabled = true;

    // Candidate-specific fields
    private String firstName;
    private String lastName;
    private String mobileNumber;
    private String resumeUrl; // e.g., S3 link
    @Column(columnDefinition = "TEXT")
    private String skills; // Can store JSON string of skills
    private String education;
    private Integer experienceYears;
    private boolean profileCompleted = false;

    // Recruiter/Admin-specific fields
    private String organization; // company name or ID
    private String designation;  // HR Manager, Recruiter, Interviewer
    private String department;
    private boolean twoFactorEnabled = false;

    // System fields
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;
    private String avatarUrl;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
