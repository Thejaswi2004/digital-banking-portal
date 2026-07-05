package com.tcs.digitalbankingportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {

    private String message;
    private String token;
    private String role;

    private Long userId;
    private String fullName;
    private String accountNumber;
    private Double balance;
}