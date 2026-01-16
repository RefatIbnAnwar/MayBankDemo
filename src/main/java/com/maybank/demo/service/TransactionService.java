package com.maybank.demo.service;

import com.maybank.demo.dto.CreateTransactionRequestDTO;
import com.maybank.demo.dto.TransactionDTO;
import java.util.List;

public interface TransactionService {
    List<TransactionDTO> getAccountTransactions(String accountId, int limit, int offset);
    TransactionDTO createTransaction(CreateTransactionRequestDTO request);
}
