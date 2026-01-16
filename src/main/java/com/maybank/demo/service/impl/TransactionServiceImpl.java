package com.maybank.demo.service.impl;

import com.maybank.demo.dto.CreateTransactionRequestDTO;
import com.maybank.demo.dto.TransactionDTO;
import com.maybank.demo.entity.Account;
import com.maybank.demo.entity.Transaction;
import com.maybank.demo.repository.AccountRepository;
import com.maybank.demo.repository.TransactionRepository;
import com.maybank.demo.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    
    @Override
    public List<TransactionDTO> getAccountTransactions(String accountId, int limit, int offset) {
        // Verify account exists
        if (!accountRepository.existsById(accountId)) {
            throw new RuntimeException("Account not found with ID: " + accountId);
        }
        
        Page<Transaction> transactions = transactionRepository
                .findByFromAccountIdOrderByCreatedAtDesc(
                        accountId,
                        PageRequest.of(offset / limit, limit)
                );
        
        return transactions.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public TransactionDTO createTransaction(CreateTransactionRequestDTO request) {
        // Verify both accounts exist
        Account fromAccount = accountRepository.findById(request.getFromAccountId())
                .orElseThrow(() -> new RuntimeException("From account not found: " + request.getFromAccountId()));
        
        Account toAccount = accountRepository.findById(request.getToAccountId())
                .orElseThrow(() -> new RuntimeException("To account not found: " + request.getToAccountId()));
        
        // Validate sufficient balance
        if (fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance in account: " + request.getFromAccountId());
        }
        
        // Create and save transaction
        Transaction transaction = Transaction.builder()
                .fromAccountId(request.getFromAccountId())
                .toAccountId(request.getToAccountId())
                .amount(request.getAmount())
                .type(Transaction.TransactionType.valueOf(request.getType()))
                .status(Transaction.TransactionStatus.COMPLETED)
                .description(request.getDescription())
                .build();
        
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        // Update account balances
        fromAccount.setBalance(fromAccount.getBalance().subtract(request.getAmount()));
        toAccount.setBalance(toAccount.getBalance().add(request.getAmount()));
        
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
        
        return toDTO(savedTransaction);
    }
    
    private TransactionDTO toDTO(Transaction transaction) {
        return TransactionDTO.builder()
                .id(transaction.getId())
                .fromAccountId(transaction.getFromAccountId())
                .toAccountId(transaction.getToAccountId())
                .amount(transaction.getAmount())
                .type(transaction.getType().toString())
                .status(transaction.getStatus().toString())
                .description(transaction.getDescription())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
