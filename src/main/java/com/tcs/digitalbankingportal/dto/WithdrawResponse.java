package com.tcs.digitalbankingportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WithdrawResponse {

    private String message;
    private Double updatedBalance;
}