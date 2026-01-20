package com.example.walletnanban.backend.dto;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class SalaryStatusResponse {

    private boolean salarySet;
    private BigDecimal salary;

    public SalaryStatusResponse(boolean salarySet, BigDecimal salary) {
        this.salarySet = salarySet;
        this.salary = salary;
    }

}
