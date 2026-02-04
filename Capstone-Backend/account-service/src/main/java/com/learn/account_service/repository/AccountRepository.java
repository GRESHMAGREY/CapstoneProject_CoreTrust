package com.learn.account_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.learn.account_service.enums.AccountStatus;
import com.learn.account_service.model.Account;

import java.util.List;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByCustomerId(Long customerId);

    long countByStatus(AccountStatus status);

}
