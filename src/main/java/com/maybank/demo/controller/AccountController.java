package com.maybank.demo.controller;

import com.maybank.demo.dto.AccountDTO;
import com.maybank.demo.dto.CreateAccountRequestDTO;
import com.maybank.demo.dto.UpdateAccountRequestDTO;
import com.maybank.demo.service.AccountService;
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
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Tag(name = "Accounts", description = "Account management operations")
public class AccountController {
    
    private final AccountService accountService;
    
    @GetMapping
    @Operation(summary = "Get all accounts", description = "Retrieve a list of all customer accounts")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of accounts retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = AccountDTO.class)))
    })
    public ResponseEntity<List<AccountDTO>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }
    
    @GetMapping("/{accountId}")
    @Operation(summary = "Get account by ID", description = "Retrieve a specific account by its ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    public ResponseEntity<AccountDTO> getAccountById(
            @Parameter(description = "Account ID", example = "550e8400-e29b-41d4-a716-446655440000")
            @PathVariable String accountId) {
        return ResponseEntity.ok(accountService.getAccountById(accountId));
    }
    
    @PostMapping
    @Operation(summary = "Create a new account", description = "Create a new customer account")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Account created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    public ResponseEntity<AccountDTO> createAccount(@Valid @RequestBody CreateAccountRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
    }
    
    @PutMapping("/{accountId}")
    @Operation(summary = "Update account", description = "Update an existing account")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account updated successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    public ResponseEntity<AccountDTO> updateAccount(
            @Parameter(description = "Account ID")
            @PathVariable String accountId,
            @Valid @RequestBody UpdateAccountRequestDTO request) {
        return ResponseEntity.ok(accountService.updateAccount(accountId, request));
    }
    
    @DeleteMapping("/{accountId}")
    @Operation(summary = "Delete account", description = "Delete an existing account")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Account deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found")
    })
    public ResponseEntity<Void> deleteAccount(
            @Parameter(description = "Account ID")
            @PathVariable String accountId) {
        accountService.deleteAccount(accountId);
        return ResponseEntity.noContent().build();
    }
}
