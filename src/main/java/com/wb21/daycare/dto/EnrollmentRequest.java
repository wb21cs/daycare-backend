package com.wb21.daycare.dto;

public record EnrollmentRequest(
    Long parentId,
    Long childId
) {}
