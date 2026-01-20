package com.example.walletnanban.backend.repository;

import com.example.walletnanban.backend.model.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("""
        SELECT COALESCE(SUM(e.amount), 0)
        FROM Expense e
        WHERE e.userId = :userId
          AND MONTH(e.expenseDate) = :month
          AND YEAR(e.expenseDate) = :year
    """)
    BigDecimal getTotalExpense(
            @Param("userId") Long userId,
            @Param("month") int month,
            @Param("year") int year
    );
}
