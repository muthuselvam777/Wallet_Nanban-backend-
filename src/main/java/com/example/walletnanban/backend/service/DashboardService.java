package com.example.walletnanban.backend.service;

import com.example.walletnanban.backend.dto.DashboardResponse;
import com.example.walletnanban.backend.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DashboardService {

    private final ExpenseRepository expenseRepository;
    private final SalaryService salaryService;

    public DashboardService(
            ExpenseRepository expenseRepository,
            SalaryService salaryService
    ) {
        this.expenseRepository = expenseRepository;
        this.salaryService = salaryService;
    }

    public DashboardResponse getDashboard(Long userId, int month, int year) {

        BigDecimal salary =
                salaryService.getSalaryForMonth(userId, month, year);

        BigDecimal totalExpense =
                expenseRepository.getTotalExpense(userId, month, year);

        BigDecimal balance = salary.subtract(totalExpense);

        return new DashboardResponse(salary, totalExpense, balance);
    }
}
