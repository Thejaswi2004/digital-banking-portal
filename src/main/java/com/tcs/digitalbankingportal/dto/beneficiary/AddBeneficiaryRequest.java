package com.tcs.digitalbankingportal.dto.beneficiary;

import lombok.Data;

@Data
public class AddBeneficiaryRequest {

    private Long userId;
    private String beneficiaryName;
    private String accountNumber;
    private String bankName;
}