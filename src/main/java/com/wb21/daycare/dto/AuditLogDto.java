package com.wb21.daycare.dto;

import java.time.LocalDateTime;

public record AuditLogDto(
    Long id,
    String action,
    String actor,
    String target,
    String details,
    LocalDateTime timestamp
) {}
