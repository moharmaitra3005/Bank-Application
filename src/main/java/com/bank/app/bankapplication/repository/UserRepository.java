package com.bank.app.bankapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.app.bankapplication.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByEmail(String email);
    Boolean existsByAccountNumber(String accountNumber);
    User findByAccountNumber(String accountNumber);
}
