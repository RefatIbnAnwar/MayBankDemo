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
@Schema(description = "Create Account Request DTO")
public class CreateAccountRequestDTO {
    
    @NotBlank(message = "Account number is required")
    @Schema(description = "Account number", example = "1234567890")
    private String accountNumber;
    
    @NotBlank(message = "Account holder name is required")
    @Schema(description = "Name of the account holder", example = "John Doe")
    private String accountHolder;
    
    @NotNull(message = "Initial balance is required")
    @Positive(message = "Initial balance must be positive")
    @Schema(description = "Initial account balance", example = "5000.00")
    private BigDecimal initialBalance;
}
