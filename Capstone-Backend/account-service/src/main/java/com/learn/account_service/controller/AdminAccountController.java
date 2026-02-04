package com.learn.account_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.account_service.enums.AccountStatus;
import com.learn.account_service.model.Account;
import com.learn.account_service.service.AccountService;

@RestController
@RequestMapping("/admin/accounts")
public class AdminAccountController {

    private final AccountService accountService;

    public AdminAccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PutMapping("/approve/{accountId}")
    public Account approveAccount(@PathVariable Long accountId) {
        return accountService.updateAccountStatus(accountId, AccountStatus.APPROVED);
    }

    @PutMapping("/reject/{accountId}")
    public Account rejectAccount(@PathVariable Long accountId) {
        return accountService.updateAccountStatus(accountId, AccountStatus.REJECTED);
    }
    
    @GetMapping("/all")
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

}
