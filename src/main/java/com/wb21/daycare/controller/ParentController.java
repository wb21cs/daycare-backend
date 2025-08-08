package com.wb21.daycare.controller;

import com.wb21.daycare.dto.CreateParentRequest;
import com.wb21.daycare.model.Parent;
import com.wb21.daycare.service.ParentService;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/parents")
public class ParentController {
    
    @Autowired
    public ParentService parentService;

    @PostMapping("")
    public ResponseEntity<?> postCreateParent(@RequestBody(required = false) CreateParentRequest request) {
        try {
            if (request == null) {
                return ResponseEntity.badRequest().body("Request body is missing.");
            }

            if (request.firstName() == null || request.firstName().isBlank()) {
                return ResponseEntity.badRequest().body("First name is required.");
            }

            if (request.lastName() == null || request.lastName().isBlank()) {
                return ResponseEntity.badRequest().body("Last name is required.");
            }

            if (request.email() == null || request.email().isBlank()) {
                return ResponseEntity.badRequest().body("Email is required.");
            }

            if (request.password() == null || request.password().isBlank()) {
                return ResponseEntity.badRequest().body("Password is required.");
            }

            Parent parent = parentService.createParent(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(parent);

        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.badRequest().body("Email already in use or constraint violation.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Unexpected error: " + e.getMessage());
        }
    }

    

    // GET /parents
    @GetMapping
    public ResponseEntity<?> getChildren() {
        try {
            return ResponseEntity.ok(parentService.getAllParentDtos());
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to retrieve parents.");
        }
    }

    // GET /parents/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getMethodName(@PathVariable Long userId) {
        try {
            return ResponseEntity.ok(parentService.getParentByUserId(userId));
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parent not found.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to retrieve children.");
        }    }
    

    // GET /parents/{parentId}/children
    @GetMapping("/{parentId}/children")
    public ResponseEntity<?> getChildrenByParentId(@PathVariable Long parentId) {
        try {
            return ResponseEntity.ok(parentService.getChildrenByParentId(parentId));
        
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Parent not found.");
        
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Failed to retrieve children.");
        }
    }
}
