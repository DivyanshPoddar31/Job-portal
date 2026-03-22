package com.jobportal.controller;

import com.jobportal.dto.JobPostDto;
import com.jobportal.service.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal; // 🔴 NEW: Import this!
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public ResponseEntity<List<JobPostDto>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @PreAuthorize("hasRole('EMPLOYER')") 
    @PostMapping
    // 🔴 THE FIX: Remove the @RequestParam and add Principal
    public ResponseEntity<JobPostDto> createJob(@RequestBody JobPostDto jobDto, Principal principal) {
        
        // Spring Security securely injects the Principal based on the validated JWT
        String loggedInUserEmail = principal.getName(); 
        
        // Now we pass the guaranteed, verified email to the service
        JobPostDto createdJob = jobService.createJob(jobDto, loggedInUserEmail);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdJob);
    }
}