package com.learn.account_service.controller;

import com.learn.account_service.model.Account;
import com.learn.account_service.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // CUSTOMER – open account
    @PostMapping("/open")
    public Account openAccount(@RequestBody Account account) {
        return accountService.openAccount(account);
    }

    // CUSTOMER – view account
    @GetMapping("/{accountId}")
    public Account viewAccount(@PathVariable Long accountId) {
        return accountService.viewAccount(accountId);
    }

    //  ADDED: INTERNAL endpoint for loan & creditcard services
    // NO JWT REQUIRED
    @GetMapping("/internal/{accountId}")
    public Account viewAccountInternal(@PathVariable Long accountId) {
        return accountService.viewAccount(accountId);
    }
    
    @GetMapping("/viewAccountByCustomer/{customerId}")
    public Account viewAccountByCustomer(@PathVariable Long customerId) {
        return accountService.viewAccountByCustomerId(customerId);
    }

    @PutMapping("/{accountId}")
    public Account updateAccount(
            @PathVariable Long accountId,
            @RequestBody Account updatedAccount
    ) {
        return accountService.updateAccount(accountId, updatedAccount);
    }


    
}

