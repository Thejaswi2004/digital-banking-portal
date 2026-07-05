package com.tcs.digitalbankingportal.repository;

import com.tcs.digitalbankingportal.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

            
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findTop5ByUserIdOrderByTransactionDateDesc(Long userId);
    List<Transaction> findAll();
}