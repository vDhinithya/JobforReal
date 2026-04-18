package com.jobportal.Job.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SystemAnalyticsDTO {
    private long totalUsers;
    private long totalEmployers;
    private long totalApplicants;
    private long totalJobs;
    private long activeJobs;
    private long totalApplications;
}