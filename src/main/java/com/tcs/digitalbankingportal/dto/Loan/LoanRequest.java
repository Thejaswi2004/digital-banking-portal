package com.tcs.digitalbankingportal.dto.Loan;

import lombok.Data;

@Data
public class LoanRequest {

    private Long userId;
    private Double loanAmount;
    private String loanType;
}