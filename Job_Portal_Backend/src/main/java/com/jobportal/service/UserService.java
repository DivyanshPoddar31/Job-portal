package com.jobportal.service;

import com.jobportal.config.JwtUtil;
import com.jobportal.dto.UserDto;
import com.jobportal.dto.UserRegistrationDto;
import com.jobportal.model.Token;
import com.jobportal.model.User;
import com.jobportal.repository.TokenRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TokenRepository tokenRepository; // 🔴 NEW: Bring in the Token Repo
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // Standard Constructor
    public UserService(UserRepository userRepository, TokenRepository tokenRepository, 
                       PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // Example of your Register method (Keep your existing one if it's different!)
 // 🔴 UPDATED: Accept the DTO instead of the User Entity
 // 🔴 Notice the return type is now UserDto
    public UserDto registerUser(UserRegistrationDto dto) {
        if (userRepository.findByEmail(dto.email()).isPresent()) {
            throw new RuntimeException("Email is already registered!");
        }

        User user = new User();
        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password())); 
        user.setRole(User.Role.valueOf(dto.role().toUpperCase())); 

        // 1. Save the entity to the database
        User savedUser = userRepository.save(user);

        // 2. "Box" it into a safe DTO to return to the Controller
        return new UserDto(
            savedUser.getId(), 
            savedUser.getEmail(), 
            savedUser.getRole().name()
        );
    }

    // 🔴 UPDATED: The Login Method
    @Transactional
    public String verifyAndLogin(String email, String password) {
        // 1. Find the user
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        // 2. Check the password using BCrypt
        if (passwordEncoder.matches(password, user.getPassword())) {
            
            // 3. Generate the token
            String jwt = jwtUtil.generateToken(user.getEmail());

            // 4. (Optional but recommended) Delete old tokens so they only have 1 active device
            tokenRepository.deleteByUserId(user.getId());

            // 5. Save the new token to the database!
            Token token = new Token();
            token.setJwtToken(jwt);
            token.setRevoked(false);
            token.setUser(user);
            tokenRepository.save(token);

            // 6. Return the token to React/Postman
            return jwt;
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}