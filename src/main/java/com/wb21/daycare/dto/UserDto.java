package com.wb21.daycare.dto;

import java.time.LocalDateTime;

import com.wb21.daycare.model.User.Role;

public record UserDto(
    Long id,
    String firstName,
    String lastName,
    String email,
    Role role,
    LocalDateTime creationDate) {}