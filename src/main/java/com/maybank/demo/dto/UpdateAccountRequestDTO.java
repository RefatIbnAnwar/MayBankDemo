package com.maybank.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Update Account Request DTO")
public class UpdateAccountRequestDTO {
    
    @Schema(description = "Updated account holder name", example = "Jane Doe")
    private String accountHolder;
    
    @Schema(description = "Updated account status", example = "ACTIVE", allowableValues = {"ACTIVE", "INACTIVE", "SUSPENDED", "CLOSED"})
    private String status;
}
