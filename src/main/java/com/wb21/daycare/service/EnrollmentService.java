package com.wb21.daycare.service;

// import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wb21.daycare.dto.EnrollmentDto;
import com.wb21.daycare.model.Child;
import com.wb21.daycare.model.Enrollment;
import com.wb21.daycare.model.Enrollment.Status;
// import com.wb21.daycare.model.Parent;
import com.wb21.daycare.repository.ChildRepository;
import com.wb21.daycare.repository.EnrollmentRepository;
// import com.wb21.daycare.repository.ParentRepository;

@Service
public class EnrollmentService {
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    // @Autowired
    // private ParentRepository parentRepository;

    @Autowired
    private ChildRepository childRepository;

    @Autowired
    private AuditService auditService;

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public List<EnrollmentDto> getAllEnrollmentDtos() {
        return enrollmentRepository.findAll().stream()
            .map(e -> new EnrollmentDto(
                e.getId(),
                e.getChild().getId(),
                e.getChild().getFirstName() + " " + e.getChild().getLastName(),
                e.getStatus(),
                e.getSubmittedAt(),
                e.getDecisionAt(),
                e.getNote()
            ))
            .toList();
    }


    public Enrollment createEnrollment(Long parentId, Long childId) {
        // 1. Check if child exists
        Child child = childRepository.findById(childId)
            .orElseThrow(() -> new NoSuchElementException("Child not found."));

        // 2. Optional: Check if enrollment already exists
        if (enrollmentRepository.findByChild_Id(childId).isPresent()) {
            throw new IllegalArgumentException("This child already has an enrollment request.");
        }

        // 3. Build and save enrollment
        Enrollment enrollment = Enrollment.builder()
            .child(child)
            .status(Enrollment.Status.PENDING)
            .submittedAt(LocalDateTime.now())
            .build();

        return enrollmentRepository.save(enrollment);
    }

    public Enrollment getEnrollmentById(Long enrollmentId) {
        return enrollmentRepository.findById(enrollmentId)
            .orElseThrow(() -> new NoSuchElementException("Enrollment not found"));
    };

    public Enrollment createEnrollment(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment approveEnrollment(Long enrollmentId) {
        Enrollment existing = getEnrollmentById(enrollmentId);
        existing.setStatus(Status.APPROVED);
        existing.setDecisionAt(LocalDateTime.now());

        Enrollment saved = enrollmentRepository.save(existing);

        auditService.log(
            "ENROLLMENT_REJECTED",
            "admin@example.com", // TODO: Replace with real user email or ID later
            "enrollment:" + saved.getId(),
            "Rejected enrollment for child ID " + saved.getChild().getId()
        );

        return saved;
    };

    public Enrollment rejectEnrollment(Long enrollmentId) {
        Enrollment existing = getEnrollmentById(enrollmentId);
        existing.setStatus(Status.REJECTED);
        existing.setDecisionAt(LocalDateTime.now());

        Enrollment saved = enrollmentRepository.save(existing);

        auditService.log(
            "ENROLLMENT_APPROVED",
            "admin@example.com", // TODO: Replace with real user email or ID later
            "enrollment:" + saved.getId(),
            "Approved enrollment for child ID " + saved.getChild().getId()
        );

        return saved;
    };
}
