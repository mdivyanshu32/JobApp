package com.divyansh.JobApp.service;

import com.divyansh.JobApp.model.User;
import com.divyansh.JobApp.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean registerUser(User user) {
        if (userRepo.existsByUsername(user.getUsername())) {
            return false;
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_CANDIDATE");
        }
        userRepo.save(user);
        return true;
    }

    public boolean existsByUsername(String username) {
        return userRepo.existsByUsername(username);
    }
}
