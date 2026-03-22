package com.jobportal.controller;

import com.jobportal.dto.ApplicationDto;
import com.jobportal.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    // Standard Constructor
    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // 🔴 SECURE: Only Seekers can apply, and the email is extracted from their token!
    // URL: POST http://localhost:9081/api/applications/1
    @PreAuthorize("hasRole('SEEKER')")
    @PostMapping("/{jobId}")
    public ResponseEntity<ApplicationDto> applyForJob(@PathVariable Long jobId, Principal principal) {
        
        String seekerEmail = principal.getName();
        ApplicationDto application = applicationService.applyForJob(jobId, seekerEmail);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(application);
    }
}