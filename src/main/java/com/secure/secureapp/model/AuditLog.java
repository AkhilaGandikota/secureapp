package com.secure.secureapp.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String action;
}