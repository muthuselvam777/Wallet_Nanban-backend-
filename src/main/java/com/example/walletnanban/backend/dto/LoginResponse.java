package com.example.walletnanban.backend.dto;

import java.math.BigDecimal;

public class LoginResponse {

    private Long userId;
    private String email;
    private String fullName;
    private String phone;
    private BigDecimal salary;
    private String token;

    public LoginResponse(
            Long userId,
            String email,
            String fullName,
            String phone,
            BigDecimal salary,
            String token
    ) {
        this.userId = userId;
        this.email = email;
        this.fullName = fullName;
        this.phone = phone;
        this.salary = salary;
        this.token = token;
    }

    public Long getUserId() { return userId; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public BigDecimal getSalary() { return salary; }
    public String getToken() { return token; }
}
