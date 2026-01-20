package com.example.walletnanban.backend.dto;

import java.math.BigDecimal;

public class SignupRequest {

    private String email;
    private String password;
    private String fullName;
    private String phone;
    private BigDecimal salary;

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public BigDecimal getSalary() { return salary; }
}
