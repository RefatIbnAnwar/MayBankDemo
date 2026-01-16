package com.maybank.demo.service.impl;

import com.maybank.demo.dto.AccountDTO;
import com.maybank.demo.dto.CreateAccountRequestDTO;
import com.maybank.demo.dto.UpdateAccountRequestDTO;
import com.maybank.demo.entity.Account;
import com.maybank.demo.repository.AccountRepository;
import com.maybank.demo.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    
    private final AccountRepository accountRepository;
    
    @Override
    public List<AccountDTO> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public AccountDTO getAccountById(String accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + accountId));
        return toDTO(account);
    }
    
    @Override
    public AccountDTO createAccount(CreateAccountRequestDTO request) {
        if (accountRepository.findByAccountNumber(request.getAccountNumber()).isPresent()) {
            throw new RuntimeException("Account number already exists: " + request.getAccountNumber());
        }
        
        Account account = Account.builder()
                .accountNumber(request.getAccountNumber())
                .accountHolder(request.getAccountHolder())
                .balance(request.getInitialBalance())
                .status(Account.AccountStatus.ACTIVE)
                .build();
        
        Account savedAccount = accountRepository.save(account);
        return toDTO(savedAccount);
    }
    
    @Override
    public AccountDTO updateAccount(String accountId, UpdateAccountRequestDTO request) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found with ID: " + accountId));
        
        if (request.getAccountHolder() != null) {
            account.setAccountHolder(request.getAccountHolder());
        }
        
        if (request.getStatus() != null) {
            account.setStatus(Account.AccountStatus.valueOf(request.getStatus()));
        }
        
        Account updatedAccount = accountRepository.save(account);
        return toDTO(updatedAccount);
    }
    
    @Override
    public void deleteAccount(String accountId) {
        if (!accountRepository.existsById(accountId)) {
            throw new RuntimeException("Account not found with ID: " + accountId);
        }
        accountRepository.deleteById(accountId);
    }
    
    private AccountDTO toDTO(Account account) {
        return AccountDTO.builder()
                .id(account.getId())
                .accountNumber(account.getAccountNumber())
                .accountHolder(account.getAccountHolder())
                .balance(account.getBalance())
                .status(account.getStatus().toString())
                .createdAt(account.getCreatedAt())
                .updatedAt(account.getUpdatedAt())
                .build();
    }
}
