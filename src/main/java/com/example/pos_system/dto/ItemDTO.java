package com.example.pos_system.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Data
public class ItemDTO {
    private Long id;
    
    @NotBlank(message = "Item name is required")
    private String name;
    
    private String description;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal price;
    
    private String barcode;
    
    @NotNull(message = "Category ID is required")
    private Long categoryId;
    
    private String categoryName;
}