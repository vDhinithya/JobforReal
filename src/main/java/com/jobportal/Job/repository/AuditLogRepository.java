package com.jobportal.Job.repository;

import com.jobportal.Job.entity.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface AuditLogRepository extends MongoRepository<AuditLog, Long> {
    List<AuditLog> findByAdminId(Long adminId);
}