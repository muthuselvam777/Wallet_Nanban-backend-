package com.example.walletnanban.backend.controller;

import com.example.walletnanban.backend.dto.ExpenseRequest;
import com.example.walletnanban.backend.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expense")
@CrossOrigin("*")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addExpense(@RequestBody ExpenseRequest request) {
        service.addExpense(request);
        return ResponseEntity.ok("Expense saved");
    }

}
