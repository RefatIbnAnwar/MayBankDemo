package com.maybank.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Create Transaction Request DTO")
public class CreateTransactionRequestDTO {
    
    @NotBlank(message = "From account ID is required")
    @Schema(description = "Source account ID", example = "550e8400-e29b-41d4-a716-446655440001")
    private String fromAccountId;
    
    @NotBlank(message = "To account ID is required")
    @Schema(description = "Destination account ID", example = "550e8400-e29b-41d4-a716-446655440002")
    private String toAccountId;
    
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    @Schema(description = "Transaction amount", example = "500.00")
    private BigDecimal amount;
    
    @NotBlank(message = "Transaction type is required")
    @Schema(description = "Type of transaction", example = "TRANSFER", allowableValues = {"TRANSFER", "DEPOSIT", "WITHDRAWAL"})
    private String type;
    
    @Schema(description = "Optional transaction description", example = "Payment for invoice #123")
    private String description;
}
