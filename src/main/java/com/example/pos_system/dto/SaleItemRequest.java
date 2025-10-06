package com.example.pos_system.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class SaleItemRequest {
    @NotNull(message = "Item ID is required")
    private Long itemId;
    
    @NotNull(message = "Quantity is required")
    @Min(1)
    private Integer quantity;
}