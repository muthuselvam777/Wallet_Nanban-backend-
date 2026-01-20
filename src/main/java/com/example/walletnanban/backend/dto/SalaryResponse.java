package com.example.walletnanban.backend.dto;

public class SalaryResponse {
    private boolean salarySet;
    public SalaryResponse(boolean salarySet) {
        this.salarySet = salarySet;
    }
    public boolean isSalarySet() { return salarySet; }
}
