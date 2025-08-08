package com.wb21.daycare.dto;

import java.time.LocalDate;
import java.util.List;

public record ChildDto(
    Long id,
    String firstName,
    String lastName,
    LocalDate birthDate,
    String address,
    String notes,
    List<SimpleParentDto> parents
) {}