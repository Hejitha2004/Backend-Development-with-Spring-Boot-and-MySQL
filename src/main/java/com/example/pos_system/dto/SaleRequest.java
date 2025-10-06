package com.example.pos_system.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;

@Data
public class SaleRequest {
    @NotEmpty(message = "Sale items cannot be empty")
    private List<SaleItemRequest> items;
    
    @NotNull(message = "Paid amount is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal paidAmount;
}
