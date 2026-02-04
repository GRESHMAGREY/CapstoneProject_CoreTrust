package com.learn.account_service.service;

import java.util.List;
import com.learn.account_service.enums.AccountStatus;
import com.learn.account_service.model.Account;

public interface AccountService {

    Account openAccount(Account account);

    Account viewAccount(Long accountId);

    Account updateAccountStatus(Long accountId, AccountStatus status);
    Account viewAccountByCustomerId(Long customerId);
    
    Account updateAccount(Long accountId, Account updatedAccount);


    List<Account> getAllAccounts();
}
