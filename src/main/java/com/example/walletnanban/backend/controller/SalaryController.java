package com.example.walletnanban.backend.controller;

import com.example.walletnanban.backend.dto.SalaryRequest;
import com.example.walletnanban.backend.dto.SalaryStatusResponse;
import com.example.walletnanban.backend.service.SalaryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary")
@CrossOrigin("*")
public class SalaryController {

    private final SalaryService salaryService;

    public SalaryController(SalaryService salaryService) {
        this.salaryService = salaryService;
    }

    @GetMapping("/status/{userId}")
    public SalaryStatusResponse checkSalaryStatus(
            @PathVariable Long userId
    ) {
        return salaryService.hasSalary(userId)
                ? salaryService.getActiveSalary(userId)
                : new SalaryStatusResponse(false, null);
    }

    @PostMapping("/set/{userId}")
    public void setSalary(
            @PathVariable Long userId,
            @RequestBody SalaryRequest request
    ) {
        salaryService.setSalary(userId, request);
    }
}
