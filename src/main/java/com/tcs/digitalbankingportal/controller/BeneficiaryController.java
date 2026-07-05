package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.dto.beneficiary.AddBeneficiaryRequest;
import com.tcs.digitalbankingportal.dto.beneficiary.AddBeneficiaryResponse;
import com.tcs.digitalbankingportal.entity.Beneficiary;
import com.tcs.digitalbankingportal.repository.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiary")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryRepository beneficiaryRepository;

    @PostMapping("/add")
    public AddBeneficiaryResponse addBeneficiary(
            @RequestBody AddBeneficiaryRequest request) {

        Beneficiary beneficiary = Beneficiary.builder()
                .userId(request.getUserId())
                .beneficiaryName(request.getBeneficiaryName())
                .accountNumber(request.getAccountNumber())
                .bankName(request.getBankName())
                .build();

        beneficiaryRepository.save(beneficiary);

        return new AddBeneficiaryResponse(
                "Beneficiary Added Successfully");
    }

    @GetMapping("/user/{userId}")
    public List<Beneficiary> getBeneficiaries(
            @PathVariable Long userId) {

        return beneficiaryRepository.findByUserId(userId);
    }
}