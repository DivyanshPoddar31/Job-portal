package com.jobportal.service;

import com.jobportal.dto.ApplicationDto;
import com.jobportal.model.Application;
import com.jobportal.model.JobPost;
import com.jobportal.model.User;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobPostRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobPostRepository jobRepository;
    private final UserRepository userRepository;

    // Standard Java Constructor (No Lombok!)
    public ApplicationService(ApplicationRepository applicationRepository, 
                              JobPostRepository jobRepository, 
                              UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    public ApplicationDto applyForJob(Long jobId, String seekerEmail) {
        // 1. Find the seeker
        User seeker = userRepository.findByEmail(seekerEmail)
                .orElseThrow(() -> new RuntimeException("Seeker not found"));

        // 2. Find the job
        JobPost job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // 3. Prevent duplicate applications
        if (applicationRepository.existsByJobPostIdAndSeekerId(job.getId(), seeker.getId())) {
            throw new RuntimeException("You have already applied for this job!");
        }

        // 4. Create and save the application
        Application application = new Application();
        application.setJobPost(job);
        application.setSeeker(seeker);
        // Status defaults to PENDING automatically

        Application savedApp = applicationRepository.save(application);

        // 5. Return the safe DTO
        return new ApplicationDto(
                savedApp.getId(),
                job.getId(),
                job.getTitle(),
                seeker.getEmail(),
                savedApp.getStatus().name(),
                savedApp.getAppliedAt()
        );
    }
}