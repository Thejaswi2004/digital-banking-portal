package com.tcs.digitalbankingportal.dto.fd;

import lombok.Data;

@Data
public class FDRequest {

    private Long userId;
    private Double amount;
    private Integer tenureMonths;
}