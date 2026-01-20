package com.example.walletnanban.backend.repository;

import com.example.walletnanban.backend.model.entity.UserSalary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Optional;

public interface UserSalaryRepository
        extends JpaRepository<UserSalary, Long> {

    Optional<UserSalary> findByUserIdAndEffectiveToIsNull(Long userId);

    @Query("""
        SELECT s FROM UserSalary s
        WHERE s.userId = :userId
          AND s.effectiveFrom <= :date
          AND (s.effectiveTo IS NULL OR s.effectiveTo >= :date)
    """)
    Optional<UserSalary> findSalaryForDate(
            @Param("userId") Long userId,
            @Param("date") LocalDate date
    );
}
