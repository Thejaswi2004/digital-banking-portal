package com.tcs.digitalbankingportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fixed_deposits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FixedDeposit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Double amount;

    private Integer tenureMonths;

    private Double interestRate;

    private String status;
}