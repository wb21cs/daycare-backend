package com.wb21.daycare.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wb21.daycare.dto.CreateUserRequest;
import com.wb21.daycare.dto.RegisterRequest;
import com.wb21.daycare.dto.ResetPasswordRequest;
import com.wb21.daycare.dto.UserDto;
import com.wb21.daycare.model.Parent;
import com.wb21.daycare.model.User;
import com.wb21.daycare.model.User.Role;
import com.wb21.daycare.repository.ParentRepository;
import com.wb21.daycare.repository.UserRepository;

import jakarta.annotation.PostConstruct;

@Service
public class UserService {
   
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ParentRepository parentRepository;
    
    @Autowired
    private AuditService auditService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${admin.email}")
    private String adminEmail;

    @Value("${admin.password}")
    private String adminPassword;

    @Value("${admin.first-name}")
    private String adminFirstName;

    @Value("${admin.last-name}")
    private String adminLastName;

    @PostConstruct
    public void initAdminUser() {
        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User();
            admin.setFirstName(adminFirstName);
            admin.setLastName(adminLastName);
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ROLE_ADMIN);
            admin.setCreationDate(LocalDateTime.now());

            userRepository.save(admin);
            System.out.println("✅ Admin user created: " + adminEmail);
        } else {
            System.out.println("✅ Admin user already exists: " + adminEmail);
        }
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    };

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    public User updateUserRole(Long id, Role newRole) {
        User user = userRepository.findById(id)
        .orElseThrow(() -> new NoSuchElementException("User not found"));

        Role oldRole = user.getRole();
        user.setRole(newRole);
        user = userRepository.save(user);

        auditService.log(
            "ROLE_CHANGED",
            "admin@example.com", // TODO: replace with current user when auth is ready
            user.getId().toString(),
            "Changed role from " + oldRole + " to " + newRole
        );
        
        return user;
    }

    public UserDto updateUser(Long userId, UserDto dto) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new NoSuchElementException("User not found"));

        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setRole(dto.role()); // Validate enum string

        userRepository.save(user);

        return new UserDto(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getRole(),
            user.getCreationDate()
        );
    }

    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new NoSuchElementException("User not found"));
        
        userRepository.delete(user);
    }


    public void registerParent(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already in use.");
        }

        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.ROLE_PARENT);
        user.setCreationDate(LocalDateTime.now());

        userRepository.save(user);

        Parent parent = Parent.builder()
        .phoneNumber(request.phoneNumber())
        .workPhone(request.workPhone())
        .relationToChild(request.relationToChild())
        .user(user)
        .build();

        parentRepository.save(parent);
    }

    public void createUserByAdmin(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already in use.");
        }

        User user = new User();
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        user.setCreationDate(LocalDateTime.now());

        userRepository.save(user);
    }

    public void resetPassword(ResetPasswordRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new NoSuchElementException("User not found."));
        user.setPassword(passwordEncoder.encode(request.newPassword()));
        userRepository.save(user);
    }
}