package com.example.walletnanban.backend.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private BigDecimal salary;
    private BigDecimal totalExpense;
    private BigDecimal balance;

    public DashboardResponse(
            BigDecimal salary,
            BigDecimal totalExpense,
            BigDecimal balance
    ) {
        this.salary = salary;
        this.totalExpense = totalExpense;
        this.balance = balance;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}
