package com.example.walletnanban.backend.controller;

import com.example.walletnanban.backend.service.SalaryService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final SalaryService salaryService;

    public ProfileController(SalaryService salaryService) {
        this.salaryService = salaryService;
    }

    @PutMapping("/salary")
    public ResponseEntity<?> updateSalary(
            @RequestBody Map<String, Integer> body,
            HttpServletRequest request
    ) {
        Long userId = (Long) request.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        Integer salary = body.get("salary");

        return ResponseEntity.ok(
                Map.of("message", "Salary updated successfully")
        );
    }
}
