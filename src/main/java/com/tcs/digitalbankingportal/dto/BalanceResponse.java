package com.tcs.digitalbankingportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BalanceResponse {

    private String accountNumber;
    private String fullName;
    private Double balance;
}