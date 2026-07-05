package com.tcs.digitalbankingportal.dto;

import lombok.Data;

@Data
public class WithdrawRequest {

    private Long userId;
    private Double amount;
}