package com.tcs.digitalbankingportal.repository;

import com.tcs.digitalbankingportal.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BeneficiaryRepository
        extends JpaRepository<Beneficiary, Long> {

    List<Beneficiary> findByUserId(Long userId);
}