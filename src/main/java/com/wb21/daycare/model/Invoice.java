package com.wb21.daycare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice {

    public enum Status {
        PAID,
        PENDING,
        OVERDUE
    }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String period;
    private Double amount;

    @Enumerated(EnumType.STRING)
    private Status paymentStatus;

    private LocalDate dueDate;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Parent parent;
}