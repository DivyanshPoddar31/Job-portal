package com.jobportal.dto;

import java.time.LocalDateTime;

public record ApplicationDto(
    Long id, 
    Long jobId, 
    String jobTitle, 
    String seekerEmail, 
    String status, 
    LocalDateTime appliedAt
) {}