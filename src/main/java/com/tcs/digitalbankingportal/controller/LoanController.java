package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.dto.Loan.LoanRequest;
import com.tcs.digitalbankingportal.dto.Loan.LoanResponse;
import com.tcs.digitalbankingportal.dto.Loan.LoanStatusRequest;
import com.tcs.digitalbankingportal.entity.Loan;
import com.tcs.digitalbankingportal.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan")
@RequiredArgsConstructor
public class LoanController {

    private final LoanRepository loanRepository;

    @PostMapping("/apply")
    public LoanResponse applyLoan(
            @RequestBody LoanRequest request) {

        Loan loan = Loan.builder()
                .userId(request.getUserId())
                .loanAmount(request.getLoanAmount())
                .loanType(request.getLoanType())
                .status("PENDING")
                .build();

        loanRepository.save(loan);

        return new LoanResponse(
                "Loan Application Submitted"
        );
    }

    @PostMapping("/update-status")
    public LoanResponse updateLoanStatus(
            @RequestBody LoanStatusRequest request) {

        Loan loan = loanRepository.findById(
                request.getLoanId())
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        loan.setStatus(request.getStatus());

        loanRepository.save(loan);

        return new LoanResponse(
                "Loan Status Updated Successfully"
        );
    }

    @GetMapping("/user/{userId}")
    public List<Loan> getLoans(
            @PathVariable Long userId) {

        return loanRepository.findByUserId(userId);
    }
}