package com.tcs.digitalbankingportal.controller;

import com.tcs.digitalbankingportal.entity.User;
import com.tcs.digitalbankingportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.tcs.digitalbankingportal.entity.Transaction;
import com.tcs.digitalbankingportal.repository.TransactionRepository;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    @GetMapping("/locked-users")
    public List<User> getLockedUsers() {
        return userRepository.findByAccountLockedTrue();
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @GetMapping("/transactions")
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}