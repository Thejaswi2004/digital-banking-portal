package com.tcs.digitalbankingportal.dto;

import lombok.Data;

@Data
public class DepositRequest {

    private Long userId;
    private Double amount;
}