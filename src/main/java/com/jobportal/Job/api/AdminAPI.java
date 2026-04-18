package com.jobportal.Job.api;

import com.jobportal.Job.dto.ResponseDTO;
import com.jobportal.Job.dto.SystemAnalyticsDTO;
import com.jobportal.Job.dto.UserDTO;
import com.jobportal.Job.entity.AuditLog;
import com.jobportal.Job.exceptions.JobPortalException;
import com.jobportal.Job.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@Validated
@RequestMapping("/admin")
public class AdminAPI {

    @Autowired
    private AdminService adminService;

    // Approve or Reject a job listing
    @PutMapping("/jobs/{jobId}/status")
    public ResponseEntity<ResponseDTO> updateJobStatus(
            @PathVariable Long jobId,
            @RequestParam String status,
            @RequestHeader("adminId") Long adminId) throws JobPortalException {

        adminService.updateJobStatus(jobId, status, adminId);
        return new ResponseEntity<>(new ResponseDTO("Job status updated to " + status), HttpStatus.OK);
    }

    // Monitor user activity
    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return new ResponseEntity<>(adminService.getAllUsers(), HttpStatus.OK);
    }

    // Generate analytical reports
    @GetMapping("/analytics")
    public ResponseEntity<SystemAnalyticsDTO> getAnalytics() {
        return new ResponseEntity<>(adminService.getSystemAnalytics(), HttpStatus.OK);
    }

    // Audit logs for system integrity
    @GetMapping("/audit-logs")
    public ResponseEntity<List<AuditLog>> getAuditLogs() {
        return new ResponseEntity<>(adminService.getAuditLogs(), HttpStatus.OK);
    }
}