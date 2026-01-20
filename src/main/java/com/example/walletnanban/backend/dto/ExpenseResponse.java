package com.example.walletnanban.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseResponse {

    private Long id;
    private BigDecimal amount;
    private String category;
    private LocalDate expenseDate;

    public ExpenseResponse(
            Long id,
            BigDecimal amount,
            String category,
            LocalDate expenseDate
    ) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.expenseDate = expenseDate;
    }


}
