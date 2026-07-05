package com.tcs.digitalbankingportal.dto;

import lombok.Data;

@Data
public class TransferRequest {

    private Long fromUserId;
    private String beneficiaryAccountNumber;
    private Long toUserId;
    private Double amount;
}