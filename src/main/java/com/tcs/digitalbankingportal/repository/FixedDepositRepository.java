package com.tcs.digitalbankingportal.repository;

import com.tcs.digitalbankingportal.entity.FixedDeposit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FixedDepositRepository
        extends JpaRepository<FixedDeposit, Long> {

    List<FixedDeposit> findByUserId(Long userId);
}