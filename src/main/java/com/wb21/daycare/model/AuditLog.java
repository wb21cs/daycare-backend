package com.wb21.daycare.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "audit_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;        // e.g., "ROLE_CHANGED", "ENROLLMENT_APPROVED"
    private String actor;         // email or user ID of who did the action
    private String target;        // user/enrollment/child ID involved
    private String details;       // description (e.g., "Changed role from PARENT to ADMIN")
    
    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;
}
