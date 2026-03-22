package com.jobportal.service;

import com.jobportal.dto.JobPostDto;
import com.jobportal.model.JobPost;
import com.jobportal.model.User;
import com.jobportal.repository.JobPostRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {
    
    private final JobPostRepository jobRepository;
    private final UserRepository userRepository;

    // 🔴 THE FIX: We manually created this constructor instead of using Lombok!
    public JobService(JobPostRepository jobRepository, UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    private JobPostDto mapToDto(JobPost job) {
        return new JobPostDto(
            job.getId(),
            job.getTitle(),
            job.getDescription(),
            job.getLocation(),
            job.getSalary(),
            job.getEmployer().getEmail(), // This will work once we update User.java!
            job.getPostedAt()
        );
    }

    public List<JobPostDto> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public JobPostDto createJob(JobPostDto jobDto, String employerEmail) {
        User employer = userRepository.findByEmail(employerEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        JobPost job = new JobPost();
        job.setTitle(jobDto.title());
        job.setDescription(jobDto.description());
        job.setLocation(jobDto.location());
        job.setSalary(jobDto.salary());
        job.setEmployer(employer);

        JobPost savedJob = jobRepository.save(job);
        return mapToDto(savedJob);
    }
}