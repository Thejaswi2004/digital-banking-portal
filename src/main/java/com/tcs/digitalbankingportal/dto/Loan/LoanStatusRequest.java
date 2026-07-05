package com.tcs.digitalbankingportal.dto.Loan;


import lombok.Data;

@Data
public class LoanStatusRequest {

    private Long loanId;
    private String status;
}