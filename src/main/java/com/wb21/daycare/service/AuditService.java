package com.wb21.daycare.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wb21.daycare.dto.AuditLogDto;
import com.wb21.daycare.model.AuditLog;
import com.wb21.daycare.repository.AuditLogRepository;


@Service
public class AuditService {
    @Autowired
    private AuditLogRepository auditLogRepository;

    

    public List<AuditLogDto> getAllLogs() {
        return auditLogRepository.findAll().stream()
            .map(log -> new AuditLogDto(
                log.getId(),
                log.getAction(),
                log.getActor(),
                log.getTarget(),
                log.getDetails(),
                log.getTimestamp()
            ))
            .toList();
    }

    public void log(String action, String actor, String target, String details) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setActor(actor);
        log.setTarget(target);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        auditLogRepository.save(log);
    }
}
