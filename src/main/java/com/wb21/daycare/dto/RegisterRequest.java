package com.wb21.daycare.dto;

public record RegisterRequest(
    String firstName,
    String lastName,
    String email,
    String password,
    String phoneNumber,
    String workPhone,
    String relationToChild
    ) {}