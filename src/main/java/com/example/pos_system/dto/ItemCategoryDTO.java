package com.example.pos_system.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class ItemCategoryDTO {
    private Long id;
    
    @NotBlank(message = "Category name is required")
    private String name;
    
    private String description;
}