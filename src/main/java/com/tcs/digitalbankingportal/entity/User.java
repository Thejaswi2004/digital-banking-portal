package com.tcs.digitalbankingportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Integer failedAttempts;

    private Boolean accountLocked;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String mobile;

    private String password;

    private Double balance;

    private String accountNumber;
}