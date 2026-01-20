package com.example.walletnanban.backend.service;

import com.example.walletnanban.backend.dto.SalaryRequest;
import com.example.walletnanban.backend.dto.SalaryStatusResponse;
import com.example.walletnanban.backend.model.entity.UserSalary;
import com.example.walletnanban.backend.repository.UserSalaryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class SalaryService {

    private final UserSalaryRepository repo;

    public SalaryService(UserSalaryRepository repo) {
        this.repo = repo;
    }

    // 🔹 Existing
    public SalaryStatusResponse getActiveSalary(Long userId) {
        return repo.findByUserIdAndEffectiveToIsNull(userId)
                .map(salary ->
                        new SalaryStatusResponse(
                                true,
                                salary.getSalaryAmount()
                        )
                )
                .orElse(new SalaryStatusResponse(false, null));
    }

    public boolean hasSalary(Long userId) {
        return repo.findByUserIdAndEffectiveToIsNull(userId).isPresent();
    }

    @Transactional
    public void setSalary(Long userId, SalaryRequest req) {

        repo.findByUserIdAndEffectiveToIsNull(userId)
                .ifPresent(old -> {
                    old.setEffectiveTo(LocalDate.now());
                    repo.save(old);
                });

        UserSalary salary = new UserSalary();
        salary.setUserId(userId);
        salary.setSalaryAmount(req.getSalary());
        salary.setEffectiveFrom(LocalDate.now());
        salary.setEffectiveTo(null);

        repo.save(salary);
    }
    public BigDecimal getSalaryForMonth(
            Long userId,
            int month,
            int year
    ) {

        LocalDate date = LocalDate.of(year, month, 1);

        return repo.findSalaryForDate(userId, date)
                .map(UserSalary::getSalaryAmount)
                .orElse(BigDecimal.ZERO);
    }
}
