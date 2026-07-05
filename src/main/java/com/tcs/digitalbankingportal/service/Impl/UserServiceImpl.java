package com.tcs.digitalbankingportal.service.Impl;

import com.tcs.digitalbankingportal.dto.LoginRequest;
import com.tcs.digitalbankingportal.dto.LoginResponse;
import com.tcs.digitalbankingportal.dto.RegisterRequest;
import com.tcs.digitalbankingportal.dto.RegisterResponse;
import com.tcs.digitalbankingportal.entity.User;
import com.tcs.digitalbankingportal.repository.UserRepository;
import com.tcs.digitalbankingportal.security.JwtUtil;
import com.tcs.digitalbankingportal.service.UserService;
import com.tcs.digitalbankingportal.dto.BalanceResponse;
import com.tcs.digitalbankingportal.dto.DepositRequest;
import com.tcs.digitalbankingportal.dto.DepositResponse;
import com.tcs.digitalbankingportal.dto.WithdrawRequest;
import com.tcs.digitalbankingportal.dto.WithdrawResponse;
import com.tcs.digitalbankingportal.dto.TransferRequest;
import com.tcs.digitalbankingportal.dto.TransferResponse;
import java.time.LocalDateTime;
import com.tcs.digitalbankingportal.entity.Transaction;
import com.tcs.digitalbankingportal.entity.Role;
import com.tcs.digitalbankingportal.dto.ProfileResponse;


import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import com.tcs.digitalbankingportal.entity.Transaction;
import com.tcs.digitalbankingportal.dto.TransactionResponse;
import com.tcs.digitalbankingportal.repository.TransactionRepository;


import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TransactionRepository transactionRepository;
    @Override
public ProfileResponse getProfile(Long userId) {

    User user = userRepository.findById(userId)
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    return new ProfileResponse(
            user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getMobile(),
            user.getAccountNumber(),
            user.getBalance()
    );
}
    @Override
    public RegisterResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        String accountNumber = "ACC" + System.currentTimeMillis();

        User user = User.builder()
        .fullName(request.getFullName())
        .email(request.getEmail())
        .mobile(request.getMobile())
        .password(passwordEncoder.encode(request.getPassword()))
        .balance(50000.0)
        .accountNumber(accountNumber)
        .role(Role.USER)
        .failedAttempts(0)
        .accountLocked(false)
        .build();

                

        userRepository.save(user);

        return new RegisterResponse(
                "User Registered Successfully",
                accountNumber
        );
    }
    @Override
public List<TransactionResponse> getTransactions(Long userId) {

    return transactionRepository.findByUserId(userId)
            .stream()
            .map(transaction ->
                    new TransactionResponse(
                            transaction.getTransactionType(),
                            transaction.getAmount(),
                            transaction.getTransactionDate()
                    ))
            .collect(Collectors.toList());
}
    @Override
public TransferResponse transfer(TransferRequest request) {

    User sender = userRepository.findById(
            request.getFromUserId())
            .orElseThrow(() ->
                    new RuntimeException("Sender not found"));

    User receiver = userRepository.findById(
            request.getToUserId())
            .orElseThrow(() ->
                    new RuntimeException("Receiver not found"));

    if(sender.getBalance() < request.getAmount()) {
        throw new RuntimeException("Insufficient Balance");
    }

    sender.setBalance(
            sender.getBalance() - request.getAmount());

    receiver.setBalance(
            receiver.getBalance() + request.getAmount());

    userRepository.save(sender);
    userRepository.save(receiver);
    Transaction senderTransaction = Transaction.builder()
        .userId(sender.getId())
        .transactionType("TRANSFER_SENT")
        .amount(request.getAmount())
        .transactionDate(LocalDateTime.now())
        .build();

transactionRepository.save(senderTransaction);

Transaction receiverTransaction = Transaction.builder()
        .userId(receiver.getId())
        .transactionType("TRANSFER_RECEIVED")
        .amount(request.getAmount())
        .transactionDate(LocalDateTime.now())
        .build();

transactionRepository.save(receiverTransaction);

    return new TransferResponse(
            "Fund Transfer Successful"
    );
}
    @Override
    public WithdrawResponse withdraw(WithdrawRequest request) {
        User user = userRepository.findById(request.getUserId())
        .orElseThrow(() ->
        new RuntimeException("User not found"));
        
        if (user.getBalance() < request.getAmount()) {    
            throw new RuntimeException("Insufficient Balance");
        }
        user.setBalance(
            user.getBalance() - request.getAmount()
        );
        userRepository.save(user);
        Transaction transaction = Transaction.builder()
        .userId(user.getId())
        .transactionType("WITHDRAW")
        .amount(request.getAmount())
        .transactionDate(LocalDateTime.now())
        .build();

transactionRepository.save(transaction);
        
        return new WithdrawResponse(
            "Amount Withdrawn Successfully",
            user.getBalance()
        );
    }
    @Override
    public DepositResponse deposit(DepositRequest request) {
        User user = userRepository.findById(request.getUserId())
        .orElseThrow(() ->
        new RuntimeException("User not found"));

    user.setBalance(
        user.getBalance() + request.getAmount());

    userRepository.save(user);
    Transaction transaction = Transaction.builder()
        .userId(user.getId())
        .transactionType("DEPOSIT")
        .amount(request.getAmount())
        .transactionDate(LocalDateTime.now())
        .build();
    

transactionRepository.save(transaction);

    return new DepositResponse(
        "Amount Deposited Successfully",
        user.getBalance()
    );
}
    @Override
    public BalanceResponse getBalance(Long userId) {
        
        User user = userRepository.findById(userId)
        .orElseThrow(() ->
            new RuntimeException("User not found"));
            return new BalanceResponse(
                user.getAccountNumber(),
                user.getFullName(),
                user.getBalance()
            );
        }
        @Override
        public List<TransactionResponse> getMiniStatement(Long userId) {
            
            return transactionRepository
            .findTop5ByUserIdOrderByTransactionDateDesc(userId)
            .stream()
            .map(transaction ->
                    new TransactionResponse(
                            transaction.getTransactionType(),
                            transaction.getAmount(),
                            transaction.getTransactionDate()
                    ))
            .toList();
        }
        @Override
public LoginResponse login(LoginRequest request) {

    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    // Check if account is locked
    if (Boolean.TRUE.equals(user.getAccountLocked())) {
        throw new IllegalArgumentException("Account is Locked");
    }

    // Check password
    if (!passwordEncoder.matches(
            request.getPassword(),
            user.getPassword())) {

        Integer attempts = user.getFailedAttempts();

        if (attempts == null) {
            attempts = 0;
        }

        attempts++;

        user.setFailedAttempts(attempts);

        if (attempts >= 3) {
            user.setAccountLocked(true);
        }

        userRepository.save(user);

        throw new IllegalArgumentException("Invalid Password");
    }

    // Reset failed attempts on successful login
    user.setFailedAttempts(0);
    user.setAccountLocked(false);

    userRepository.save(user);

    String token = JwtUtil.generateToken(
            user.getEmail());

    return new LoginResponse(
            "Login Successful",
            token,
            user.getRole().name(),
            user.getId(),
            user.getFullName(),
            user.getAccountNumber(),
            user.getBalance()
    );
}
        
}
