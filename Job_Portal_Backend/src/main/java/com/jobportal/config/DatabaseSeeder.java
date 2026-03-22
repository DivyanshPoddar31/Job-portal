package com.jobportal.config;

import com.jobportal.model.JobPost;
import com.jobportal.model.User;
import com.jobportal.repository.ApplicationRepository;
import com.jobportal.repository.JobPostRepository;
import com.jobportal.repository.TokenRepository;
import com.jobportal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

//@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final JobPostRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    // Standard Java Constructor for Dependency Injection
    public DatabaseSeeder(UserRepository userRepository, 
                          JobPostRepository jobRepository, 
                          ApplicationRepository applicationRepository, 
                          TokenRepository tokenRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("⏳ Wiping old database data...");

        // 1. Wipe the old slate clean (Delete children tables before parent tables!)
        applicationRepository.deleteAll();
        tokenRepository.deleteAll(); // Clear out any old saved tokens
        jobRepository.deleteAll();
        userRepository.deleteAll();

        System.out.println("🌱 Injecting fresh data...");

        // 2. Create a fresh Founder (Employer)
        User founder = new User();
        founder.setEmail("founder@startup.com");
        founder.setPassword(passwordEncoder.encode("password123")); // Securely hashed!
        founder.setRole(User.Role.EMPLOYER); 
        userRepository.save(founder);

        // 3. Create a fresh Seeker
        User seeker = new User();
        seeker.setEmail("diya@tech.com");
        seeker.setPassword(passwordEncoder.encode("password123"));
        seeker.setRole(User.Role.SEEKER);
        userRepository.save(seeker);

        // 4. Create fresh Jobs and ATTACH them to the Founder
        JobPost job1 = new JobPost();
        job1.setTitle("Lead Java Developer");
        job1.setDescription("Looking for a Spring Boot architect.");
        job1.setLocation("Remote");
        job1.setSalary(130000.0);
        job1.setEmployer(founder); // 🔴 Fixed: Assigning the job to the employer
        jobRepository.save(job1);

        JobPost job2 = new JobPost();
        job2.setTitle("Security & Network Engineer");
        job2.setDescription("Protect our infrastructure and manage access controls.");
        job2.setLocation("New York");
        job2.setSalary(115000.0);
        job2.setEmployer(founder); // 🔴 Fixed: Assigning the job to the employer
        jobRepository.save(job2);

        System.out.println("✅ FRESH DATABASE INJECTED SUCCESSFULLY!");
    }
}