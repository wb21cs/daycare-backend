package com.wb21.daycare.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Entity
@Table(name = "enrollments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {

    public enum Status {
        PENDING,
        APPROVED,
        REJECTED,
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "child_id", nullable = false, unique = true)
    private Child child;

    @Builder.Default
    @Column(nullable = false)
    private Status status = Status.PENDING; // "pending", "approved", "rejected"

    @Column(name = "submitted_at", nullable = false)
    private LocalDateTime submittedAt;

    @Column(name = "decision_at")
    private LocalDateTime decisionAt;

    private String note;
}