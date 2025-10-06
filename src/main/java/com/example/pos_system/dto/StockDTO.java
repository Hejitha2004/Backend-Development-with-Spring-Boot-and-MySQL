package com.example.pos_system.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class StockDTO {
    private Long id;
    
    @NotNull(message = "Item ID is required")
    private Long itemId;
    
    private String itemName;
    
    @NotNull(message = "Quantity is required")
    @Min(0)
    private Integer quantity;
    
    @Min(0)
    private Integer minQuantity;
}