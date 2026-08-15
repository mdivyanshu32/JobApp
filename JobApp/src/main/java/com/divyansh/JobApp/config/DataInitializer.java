package com.divyansh.JobApp.config;

import com.divyansh.JobApp.model.JobPost;
import com.divyansh.JobApp.model.User;
import com.divyansh.JobApp.repo.JobRepo;
import com.divyansh.JobApp.repo.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(JobRepo jobRepo, UserRepo userRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            // Seed Sample Users if empty
            if (userRepo.count() == 0) {
                User admin = new User(0, "admin", passwordEncoder.encode("admin123"), "admin@transformers.com", "ROLE_RECRUITER");
                User candidate = new User(0, "candidate", passwordEncoder.encode("user123"), "candidate@transformers.com", "ROLE_CANDIDATE");
                userRepo.saveAll(Arrays.asList(admin, candidate));
                System.out.println(">>> Sample Users initialized: admin (ROLE_RECRUITER) & candidate (ROLE_CANDIDATE)");
            }

            // Seed Sample Jobs if empty
            if (jobRepo.count() == 0) {
                List<JobPost> initialJobs = Arrays.asList(
                    new JobPost(0, "Senior Java Backend Engineer", 
                        "We are seeking an experienced Senior Java Developer to design scalable microservices and cloud-native solutions with Spring Boot, Docker, and Kubernetes.", 
                        4, List.of("Java", "Spring Boot", "Docker", "Kubernetes", "PostgreSQL")),
                    
                    new JobPost(0, "Full Stack React & Node Engineer", 
                        "Join our fast-paced product engineering team to build sleek, responsive user interfaces in React combined with high-performance Node.js microservices.", 
                        3, List.of("JavaScript", "React", "Node.js", "TypeScript", "AWS")),
                    
                    new JobPost(0, "Lead AI / ML Systems Engineer", 
                        "Drive innovation by deploying machine learning models into production pipelines. Experience with PyTorch, LLM fine-tuning, and MLOps architectures required.", 
                        5, List.of("Python", "Machine Learning", "PyTorch", "Docker", "AWS")),
                    
                    new JobPost(0, "DevOps & Cloud Infrastructure Architect", 
                        "Automate CI/CD deployment pipelines, manage Multi-Cloud Infrastructure as Code (Terraform), and optimize system reliability and security monitoring.", 
                        5, List.of("AWS", "Docker", "Kubernetes", "Terraform", "Python")),
                    
                    new JobPost(0, "Senior Frontend Developer (Angular & UI/UX)", 
                        "Craft modern, pixel-perfect enterprise web dashboards with Angular 17, RxJS, and clean CSS animation systems.", 
                        3, List.of("JavaScript", "Angular", "TypeScript", "CSS", "HTML")),

                    new JobPost(0, "Mobile Application Developer (Flutter & Native)", 
                        "Build beautiful cross-platform mobile apps for iOS and Android with Flutter, integrated with real-time WebSockets and cloud backend APIs.", 
                        2, List.of("Flutter", "Dart", "iOS", "Android", "REST API"))
                );
                
                jobRepo.saveAll(initialJobs);
                System.out.println(">>> Sample job posts initialized successfully! Count: " + jobRepo.count());
            }
        };
    }
}
