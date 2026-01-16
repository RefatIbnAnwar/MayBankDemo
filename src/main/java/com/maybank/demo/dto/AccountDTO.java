package com.maybank.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Account Data Transfer Object")
public class AccountDTO {
    
    @Schema(description = "Unique account identifier", example = "550e8400-e29b-41d4-a716-446655440000")
    private String id;
    
    @Schema(description = "Account number", example = "1234567890")
    private String accountNumber;
    
    @Schema(description = "Name of the account holder", example = "John Doe")
    private String accountHolder;
    
    @Schema(description = "Current account balance", example = "10000.50")
    private BigDecimal balance;
    
    @Schema(description = "Account status", example = "ACTIVE", allowableValues = {"ACTIVE", "INACTIVE", "SUSPENDED", "CLOSED"})
    private String status;
    
    @Schema(description = "Account creation date")
    private LocalDateTime createdAt;
    
    @Schema(description = "Last update date")
    private LocalDateTime updatedAt;
}
