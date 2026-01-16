package com.maybank.demo.service;

import com.maybank.demo.dto.AccountDTO;
import com.maybank.demo.dto.CreateAccountRequestDTO;
import com.maybank.demo.dto.UpdateAccountRequestDTO;
import java.util.List;

public interface AccountService {
    List<AccountDTO> getAllAccounts();
    AccountDTO getAccountById(String accountId);
    AccountDTO createAccount(CreateAccountRequestDTO request);
    AccountDTO updateAccount(String accountId, UpdateAccountRequestDTO request);
    void deleteAccount(String accountId);
}
