package com.tcs.digitalbankingportal.service;

import com.tcs.digitalbankingportal.dto.RegisterRequest;
import com.tcs.digitalbankingportal.dto.RegisterResponse;
import com.tcs.digitalbankingportal.dto.LoginRequest;
import com.tcs.digitalbankingportal.dto.LoginResponse;
import com.tcs.digitalbankingportal.dto.ProfileResponse;
import com.tcs.digitalbankingportal.dto.BalanceResponse;
import com.tcs.digitalbankingportal.dto.DepositRequest;
import com.tcs.digitalbankingportal.dto.DepositResponse;
import com.tcs.digitalbankingportal.dto.WithdrawRequest;
import com.tcs.digitalbankingportal.dto.WithdrawResponse;
import com.tcs.digitalbankingportal.dto.TransferRequest;
import com.tcs.digitalbankingportal.dto.TransferResponse;
import java.util.List;
import com.tcs.digitalbankingportal.dto.TransactionResponse;

public interface UserService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    BalanceResponse getBalance(Long userId);

    DepositResponse deposit(DepositRequest request);

    WithdrawResponse withdraw(WithdrawRequest request);

    TransferResponse transfer(TransferRequest request);

    List<TransactionResponse> getTransactions(Long userId);

    List<TransactionResponse> getMiniStatement(Long userId);

    ProfileResponse getProfile(Long userId);
    
}