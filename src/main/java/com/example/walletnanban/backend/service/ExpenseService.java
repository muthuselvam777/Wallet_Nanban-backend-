package com.example.walletnanban.backend.service;

import com.example.walletnanban.backend.dto.ExpenseRequest;
import com.example.walletnanban.backend.model.entity.Expense;
import com.example.walletnanban.backend.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {

    private final ExpenseRepository repo;

    public ExpenseService(ExpenseRepository repo) {
        this.repo = repo;
    }

    public void addExpense(ExpenseRequest req) {

        Expense expense = new Expense();

        expense.setUserId(req.getUserId());
        expense.setAmount(req.getAmount());
        expense.setCategory(req.getCategory());
        expense.setDescription(req.getDescription());
        expense.setPaymentMethod(req.getPaymentMethod());
        expense.setExpenseDate(req.getExpenseDate());

        repo.save(expense);
    }
}
