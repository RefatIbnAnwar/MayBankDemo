package com.maybank.demo.controller;

import com.maybank.demo.dto.CreateTransactionRequestDTO;
import com.maybank.demo.dto.TransactionDTO;
import com.maybank.demo.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Transactions", description = "Transaction operations")
public class TransactionController {
    
    private final TransactionService transactionService;
    
    @GetMapping("/accounts/{accountId}/transactions")
    @Operation(summary = "Get account transactions", description = "Retrieve all transactions for a specific account")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Transactions retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    public ResponseEntity<List<TransactionDTO>> getAccountTransactions(
            @Parameter(description = "Account ID")
            @PathVariable String accountId,
            @Parameter(description = "Number of transactions to return")
            @RequestParam(defaultValue = "10") int limit,
            @Parameter(description = "Number of transactions to skip")
            @RequestParam(defaultValue = "0") int offset) {
        return ResponseEntity.ok(transactionService.getAccountTransactions(accountId, limit, offset));
    }
    
    @PostMapping("/transactions")
    @Operation(summary = "Create a new transaction", description = "Create a new transaction between accounts")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Transaction created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    public ResponseEntity<TransactionDTO> createTransaction(@Valid @RequestBody CreateTransactionRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.createTransaction(request));
    }
}
