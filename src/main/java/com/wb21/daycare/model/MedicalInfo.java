package com.wb21.daycare.model;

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
public class MedicalInfo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String allergies;
    private boolean criticalAllergy;
    
    private String vaccinations;
    private String medicalConditions;
    private String medications;
    
    private String behavioralNotes;
    private boolean criticalBehavior;

    private String specialNeeds;


    @OneToOne
    @JoinColumn(name = "child_id")
    private Child child;
}