package com.wb21.daycare.dto;

import com.wb21.daycare.model.User.Role;

public record CreateUserRequest(String firstName, String lastName, String email, String password, Role role) {}