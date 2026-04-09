package com.example.usedtradingplatform.dto;

import lombok.Data;

@Data
public class RegisterDTO {
    private String username;
    private String password;
    private String confirmPassword;
    private String phone;
    private String address;
}