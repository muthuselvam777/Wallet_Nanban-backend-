package com.example.walletnanban.backend.service;

import com.example.walletnanban.backend.dto.LoginRequest;
import com.example.walletnanban.backend.dto.LoginResponse;
import com.example.walletnanban.backend.dto.SignupRequest;
import com.example.walletnanban.backend.model.entity.User;
import com.example.walletnanban.backend.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // =====================
    // ✅ SIGNUP
    // =====================
    public void signup(SignupRequest req) {

        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setEmail(req.getEmail());

        // 🔐 ENCRYPT PASSWORD
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        // ✅ SAVE USER DETAILS
        user.setFullName(req.getFullName());
        user.setPhone(req.getPhone());

        // 🔥 VERY IMPORTANT
        user.setSalary(req.getSalary()); // ← THIS FIXES NULL

        userRepo.save(user);
    }

    // =====================
    // ✅ LOGIN
    // =====================
    public LoginResponse login(LoginRequest req) {

        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = UUID.randomUUID().toString();

        return new LoginResponse(
                user.getId(),
                user.getEmail(),
                user.getFullName(),
                user.getPhone(),
                user.getSalary(),
                token
        );
    }
}

