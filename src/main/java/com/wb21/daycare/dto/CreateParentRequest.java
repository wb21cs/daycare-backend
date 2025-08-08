package com.wb21.daycare.dto;

public record CreateParentRequest(
    String firstName,
    String lastName,
    String email,
    String password,
    String relationToChild,
    String phoneNumber,
    String workPhone
) {}