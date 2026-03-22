package com.jobportal.dto;

// We can still use Java Records here because they are a native Java feature, not Lombok!
public record UserRegistrationDto(
    String email, 
    String password, 
    String role // Will be either "SEEKER" or "EMPLOYER"
) {}