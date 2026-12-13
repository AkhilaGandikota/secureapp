package com.secure.secureapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.secure.secureapp.model.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}