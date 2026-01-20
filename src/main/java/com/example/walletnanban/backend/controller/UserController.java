package com.example.walletnanban.backend.controller;

import com.example.walletnanban.backend.model.entity.User;
import com.example.walletnanban.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserController {


    private final UserRepository userRepo;

    public UserController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @GetMapping("/{userId}")
    public User getUser(@PathVariable Long userId) {
        return userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
