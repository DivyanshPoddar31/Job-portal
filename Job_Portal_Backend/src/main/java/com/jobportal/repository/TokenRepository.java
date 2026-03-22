package com.jobportal.repository;

import com.jobportal.model.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
    
    // Find a token in the database by its exact string
    Optional<Token> findByJwtToken(String jwtToken);
    
    // Find all active tokens for a specific user (useful for forcing logout on all devices)
    void deleteByUserId(Long userId);
}