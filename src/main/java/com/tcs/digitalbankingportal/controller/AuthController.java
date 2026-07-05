package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.dto.RegisterRequest;
import com.tcs.digitalbankingportal.dto.RegisterResponse;
import com.tcs.digitalbankingportal.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.tcs.digitalbankingportal.dto.LoginRequest;
import com.tcs.digitalbankingportal.dto.LoginResponse;
import com.tcs.digitalbankingportal.dto.BalanceResponse;
import com.tcs.digitalbankingportal.dto.DepositRequest;
import com.tcs.digitalbankingportal.dto.DepositResponse;
import com.tcs.digitalbankingportal.dto.WithdrawRequest;
import com.tcs.digitalbankingportal.dto.WithdrawResponse;
import com.tcs.digitalbankingportal.dto.TransferRequest;
import com.tcs.digitalbankingportal.dto.TransferResponse;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public RegisterResponse register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }
    @PostMapping("/login")
    public LoginResponse login(
        @RequestBody LoginRequest request) {
            return userService.login(request);
        }
    @GetMapping("/balance/{userId}")
    public BalanceResponse getBalance(
        @PathVariable Long userId) {
            return userService.getBalance(userId);
        }
    @PostMapping("/deposit")
    public DepositResponse deposit(
        @RequestBody DepositRequest request) {
            return userService.deposit(request);
        }
    @PostMapping("/withdraw")
    public WithdrawResponse withdraw(
        @RequestBody WithdrawRequest request) {
            return userService.withdraw(request);

        }
     @PostMapping("/transfer")
    public TransferResponse transfer(
        @RequestBody TransferRequest request) {
            return userService.transfer(request);
        }
        
}