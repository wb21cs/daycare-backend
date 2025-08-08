package com.wb21.daycare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wb21.daycare.model.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
