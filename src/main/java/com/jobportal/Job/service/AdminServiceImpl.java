package com.jobportal.Job.service;

import com.jobportal.Job.dto.AccountType;
import com.jobportal.Job.dto.JobStatus;
import com.jobportal.Job.dto.SystemAnalyticsDTO;
import com.jobportal.Job.dto.UserDTO;
import com.jobportal.Job.entity.AuditLog;
import com.jobportal.Job.entity.Job;
import com.jobportal.Job.exceptions.JobPortalException;
import com.jobportal.Job.repository.AuditLogRepository;
import com.jobportal.Job.repository.JobRepository;
import com.jobportal.Job.repository.UserRepository;
import com.jobportal.Job.utility.Utilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service(value = "adminService")
public class AdminServiceImpl implements AdminService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public void updateJobStatus(Long jobId, String status, Long adminId) throws JobPortalException {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new JobPortalException("JOB_NOT_FOUND"));

        try {
            job.setJobStatus(JobStatus.valueOf(status.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new JobPortalException("INVALID_STATUS");
        }

        jobRepository.save(job);
        logAction(adminId, "UPDATED_JOB_STATUS_TO_" + status.toUpperCase(), "JOB", jobId);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map((x) -> x.toDTO()).toList();
    }

    @Override
    public SystemAnalyticsDTO getSystemAnalytics() {
        SystemAnalyticsDTO analytics = new SystemAnalyticsDTO();

        long totalUsers = userRepository.count();
        long employers = userRepository.findAll().stream().filter(u -> u.getAccountType() == AccountType.EMPLOYER).count();
        long applicants = userRepository.findAll().stream().filter(u -> u.getAccountType() == AccountType.APPLICANT).count();

        List<Job> allJobs = jobRepository.findAll();
        long activeJobs = allJobs.stream().filter(j -> j.getJobStatus() == JobStatus.ACTIVE).count();

        // Summing up all applications across all jobs
        long totalApplications = allJobs.stream()
                .filter(j -> j.getApplicants() != null)
                .mapToLong(j -> j.getApplicants().size())
                .sum();

        analytics.setTotalUsers(totalUsers);
        analytics.setTotalEmployers(employers);
        analytics.setTotalApplicants(applicants);
        analytics.setTotalJobs(allJobs.size());
        analytics.setActiveJobs(activeJobs);
        analytics.setTotalApplications(totalApplications);

        return analytics;
    }

    @Override
    public List<AuditLog> getAuditLogs() {
        return auditLogRepository.findAll();
    }

    // Helper method to maintain system integrity logs
    private void logAction(Long adminId, String action, String targetEntity, Long targetId) throws JobPortalException {
        AuditLog log = new AuditLog();
        log.setId(Utilities.getNextSequence("audit_logs"));
        log.setAdminId(adminId);
        log.setAction(action);
        log.setTargetEntity(targetEntity);
        log.setTargetId(targetId);
        log.setTimestamp(LocalDateTime.now());
        auditLogRepository.save(log);
    }
}