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
@Schema(description = "Transaction Data Transfer Object")
public class TransactionDTO {
    
    @Schema(description = "Unique transaction identifier", example = "550e8400-e29b-41d4-a716-446655440000")
    private String id;
    
    @Schema(description = "Source account ID", example = "550e8400-e29b-41d4-a716-446655440001")
    private String fromAccountId;
    
    @Schema(description = "Destination account ID", example = "550e8400-e29b-41d4-a716-446655440002")
    private String toAccountId;
    
    @Schema(description = "Transaction amount", example = "500.00")
    private BigDecimal amount;
    
    @Schema(description = "Type of transaction", example = "TRANSFER", allowableValues = {"TRANSFER", "DEPOSIT", "WITHDRAWAL"})
    private String type;
    
    @Schema(description = "Transaction status", example = "COMPLETED", allowableValues = {"PENDING", "COMPLETED", "FAILED"})
    private String status;
    
    @Schema(description = "Transaction description", example = "Payment for invoice #123")
    private String description;
    
    @Schema(description = "Transaction creation date")
    private LocalDateTime createdAt;
}
