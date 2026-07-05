package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.dto.TransactionResponse;
import com.tcs.digitalbankingportal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.tcs.digitalbankingportal.dto.ProfileResponse;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountController {

    private final UserService userService;

    @GetMapping("/statement/{userId}")
    public List<TransactionResponse> getStatement(
            @PathVariable Long userId) {

        return userService.getTransactions(userId);
    }
    @GetMapping("/mini-statement/{userId}")
    public List<TransactionResponse> getMiniStatement(@PathVariable Long userId) {
        return userService.getMiniStatement(userId);
    }
    @GetMapping("/profile/{userId}")
public ProfileResponse getProfile(
        @PathVariable Long userId) {

    return userService.getProfile(userId);
}
}