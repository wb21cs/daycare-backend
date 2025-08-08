package com.wb21.daycare.dto;

import java.time.LocalDateTime;

import com.wb21.daycare.model.Enrollment;

public record EnrollmentDto(
    Long id,
    Long childId,
    String childFullName,
    Enrollment.Status status,
    LocalDateTime submittedAt,
    LocalDateTime decisionAt,
    String note
) {}
