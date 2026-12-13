package com.secure.secureapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.secure.secureapp.model.AuditLog;
import com.secure.secureapp.repository.AuditLogRepository;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepository repo;

    public void log(String username, String action) {

        AuditLog log = new AuditLog();
        log.setUsername(username);
        log.setAction(action);

        repo.save(log);
    }
}