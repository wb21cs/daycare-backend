package com.wb21.daycare.controller;

import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
// import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import com.wb21.daycare.dto.CreateUserRequest;
import com.wb21.daycare.dto.LoginRequest;
import com.wb21.daycare.dto.RegisterRequest;
import com.wb21.daycare.dto.ResetPasswordRequest;
import com.wb21.daycare.dto.UserDto;
import com.wb21.daycare.model.User;
import com.wb21.daycare.service.UserService;
import com.wb21.daycare.service.TokenService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    
    // POST /auth/register
    @PostMapping("/register")
    public ResponseEntity<?> postRegister(@RequestBody RegisterRequest request) {
        try {
            userService.registerParent(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Parent account created.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Registration failed.");
        }
    }
    
    // POST /auth/admin/create-user
    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/admin/create-user")
    public ResponseEntity<?> postCreateUser(@RequestBody CreateUserRequest request) {
        try {
            userService.createUserByAdmin(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("User created.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("User creation failed.");
        }
    }
    
    // POST /auth/login
    @PostMapping("/login")
    public ResponseEntity<?> postLogin(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password())
            );
            String token = tokenService.generateToken(authentication);

            User user = userService.getUserByEmail(loginRequest.email());

            UserDto userDto = new UserDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.getCreationDate()
            );

            return ResponseEntity.ok(Map.of(
                "token", token,
                "user", userDto
            ));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Login failed.");
        }
    }
    
    // POST /auth/reset-password
    @PostMapping("/reset-password")
    public ResponseEntity<?> postResetPassword(@RequestBody ResetPasswordRequest request) {
        try {
            userService.resetPassword(request);
            return ResponseEntity.ok("Password reset successfully.");
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Reset failed.");
        }
    }
    
}