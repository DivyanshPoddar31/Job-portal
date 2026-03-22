package com.jobportal.repository;

import com.jobportal.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    // A handy method to check if a user already applied for this exact job!
    boolean existsByJobPostIdAndSeekerId(Long jobId, Long seekerId);
}