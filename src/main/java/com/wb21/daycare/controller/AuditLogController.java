package com.wb21.daycare.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wb21.daycare.service.AuditService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/audit-log")
public class AuditLogController {
    
    @Autowired
    private AuditService auditLogService;


    @GetMapping
    public ResponseEntity<?> getAllLogs() {
        try {
            return ResponseEntity.ok(auditLogService.getAllLogs());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to retrieve audit logs.");
        }
    }
    
}
