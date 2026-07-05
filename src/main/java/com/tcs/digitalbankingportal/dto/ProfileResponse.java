package com.tcs.digitalbankingportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProfileResponse {

    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private String accountNumber;
    private Double balance;
}