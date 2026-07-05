package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.dto.fd.FDRequest;
import com.tcs.digitalbankingportal.dto.fd.FDResponse;
import com.tcs.digitalbankingportal.entity.FixedDeposit;
import com.tcs.digitalbankingportal.repository.FixedDepositRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fd")
@RequiredArgsConstructor
public class FDController {

    private final FixedDepositRepository repository;

    @PostMapping("/create")
    public FDResponse createFD(
            @RequestBody FDRequest request) {

        FixedDeposit fd = FixedDeposit.builder()
                .userId(request.getUserId())
                .amount(request.getAmount())
                .tenureMonths(request.getTenureMonths())
                .interestRate(7.5)
                .status("ACTIVE")
                .build();

        repository.save(fd);

        return new FDResponse(
                "FD Created Successfully"
        );
    }

    @GetMapping("/user/{userId}")
    public List<FixedDeposit> getFDs(
            @PathVariable Long userId) {

        return repository.findByUserId(userId);
    }
}