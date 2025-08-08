package com.wb21.daycare.model;

import java.time.*;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Presence {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime arrivalTime;
    private LocalTime departureTime;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "child_id")
    private Child child;
}