package com.jobportal.Job.service;

import com.jobportal.Job.dto.SystemAnalyticsDTO;
import com.jobportal.Job.dto.UserDTO;
import com.jobportal.Job.entity.AuditLog;
import com.jobportal.Job.exceptions.JobPortalException;

import java.util.List;

public interface AdminService {
    void updateJobStatus(Long jobId, String status, Long adminId) throws JobPortalException;
    List<UserDTO> getAllUsers();
    SystemAnalyticsDTO getSystemAnalytics();
    List<AuditLog> getAuditLogs();
}