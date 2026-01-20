package com.example.walletnanban.backend.service;

import com.example.walletnanban.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public Integer getSalary(Long userId) {
        return userRepo.findById(userId)
                .map(user -> user.getSalary() != null ? user.getSalary().intValue() : 0)
                .orElse(0);
    }
}

