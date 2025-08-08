package com.wb21.daycare.controller;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wb21.daycare.dto.EnrollmentDto;
import com.wb21.daycare.dto.EnrollmentRequest;
import com.wb21.daycare.model.Enrollment;
import com.wb21.daycare.repository.EnrollmentRepository;
import com.wb21.daycare.service.EnrollmentService;




@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {
    
    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    // POST /enrollments
    @PostMapping
    public ResponseEntity<?> postCreateEnrollment(@RequestBody(required = false) EnrollmentRequest request) {
        try {
            if (request == null) {
                return ResponseEntity.badRequest().body("Request can't be null.");
            }

            if (request.childId() == null) {
                return ResponseEntity.badRequest().body("ChildID is required.");
            }

            if (request.parentId() == null) {
                return ResponseEntity.badRequest().body("ParentId is required.");
            }

            Enrollment saved = enrollmentService.createEnrollment(request.parentId(), request.childId());
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parent or child not found.");
            
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body("Constraint violation or invalid data.");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("Unexpected error: " + e.getMessage());
        }
    }

    // GET /enrollments/
    @GetMapping
    public ResponseEntity<?> getEnrollments() {
        try {
            List<EnrollmentDto> enrollments = enrollmentService.getAllEnrollmentDtos();
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("Failed to retrieve enrollments.");
        }
    }

    // PUT /enrollments/{enrollmentId}/approve
    @PutMapping("/{enrollmentId}/approve")
    public ResponseEntity<?> putApproveEnrollment(@PathVariable Long enrollmentId) {
        try {
            enrollmentRepository.findById(enrollmentId)
                    .orElseThrow(() -> new NoSuchElementException("Enrollment not found."));
            Enrollment updated = enrollmentService.approveEnrollment(enrollmentId);
            return ResponseEntity.ok(updated);
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Approving enrollment failed.");
        }
    }

    // PUT /enrollments/{enrollmentId}/reject
    @PutMapping("/{enrollmentId}/reject")
    public ResponseEntity<?> putRejectEnrollment(@PathVariable Long enrollmentId) {
        try {
            enrollmentRepository.findById(enrollmentId)
                    .orElseThrow(() -> new NoSuchElementException("Enrollment not found."));
            Enrollment updated = enrollmentService.rejectEnrollment(enrollmentId);
            return ResponseEntity.ok(updated);
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Rejecting enrollment failed.");
        }
    }
    

}
