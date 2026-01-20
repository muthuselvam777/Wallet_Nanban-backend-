package com.example.walletnanban.backend.dto;

import java.math.BigDecimal;

public class UserProfileResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private BigDecimal salary;

    public UserProfileResponse(
            Long id,
            String fullName,
            String email,
            String phone,
            BigDecimal salary
    ) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public BigDecimal getSalary() { return salary; }
}
