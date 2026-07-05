package com.tcs.digitalbankingportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DepositResponse {

    private String message;
    private Double updatedBalance;
}