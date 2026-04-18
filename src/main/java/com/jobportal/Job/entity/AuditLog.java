package com.jobportal.Job.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "audit_logs")
public class AuditLog {
    @Id
    private Long id;
    private Long adminId;
    private String action;
    private String targetEntity; // e.g., "JOB", "USER"
    private Long targetId;
    private LocalDateTime timestamp;
}