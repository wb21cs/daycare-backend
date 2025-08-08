package com.wb21.daycare.dto;

public record ParentDto(
    Long id,
    String relationToChild,
    String phoneNumber,
    String workPhone,
    SimpleUserDto user
) {}
