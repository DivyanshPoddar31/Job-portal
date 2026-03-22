package com.jobportal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "active_tokens")
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Store the actual JWT string
    @Column(unique = true, length = 500)
    private String jwtToken;

    // A flag to immediately kill a token if needed
    private boolean isRevoked;

    // Link the token directly to the User who generated it
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // --- CONSTRUCTORS, GETTERS, & SETTERS ---
    public Token() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getJwtToken() { return jwtToken; }
    public void setJwtToken(String jwtToken) { this.jwtToken = jwtToken; }

    public boolean isRevoked() { return isRevoked; }
    public void setRevoked(boolean revoked) { this.isRevoked = revoked; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}