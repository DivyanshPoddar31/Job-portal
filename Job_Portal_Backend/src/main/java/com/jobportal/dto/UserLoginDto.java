package com.jobportal.dto;

public record UserLoginDto(
    String email, 
    String password
) {}