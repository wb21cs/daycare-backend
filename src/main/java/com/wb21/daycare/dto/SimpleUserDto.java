package com.wb21.daycare.dto;

import java.time.LocalDateTime;

public record SimpleUserDto(
    Long id,
    String firstName,
    String lastName,
    String email,
    String role,
    LocalDateTime creationDate
) {}
