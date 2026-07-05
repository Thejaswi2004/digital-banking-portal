package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.dto.TransactionResponse;
import com.tcs.digitalbankingportal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final UserService userService;

    @GetMapping("/{userId}")
    public List<TransactionResponse> getTransactions(
            @PathVariable Long userId) {

        return userService.getTransactions(userId);
    }
}