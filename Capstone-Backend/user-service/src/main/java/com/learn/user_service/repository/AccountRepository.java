package com.learn.user_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.user_service.enums.AccountStatus;
import com.learn.user_service.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findByCustomerId(Long customerId);
    long countByStatus(AccountStatus status);
}
