package com.jobportal.dto;

import java.time.LocalDateTime;

public record JobPostDto(
    Long id, 
    String title, 
    String description, 
    String location, 
    Double salary, 
    String employerEmail, 
    LocalDateTime postedAt
) {}