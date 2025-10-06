package com.example.pos_system.controller;

import com.example.pos_system.dto.ItemCategoryDTO;
import com.example.pos_system.service.ItemCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Item Categories", description = "Item Category Management APIs")
public class ItemCategoryController {
    
    private final ItemCategoryService categoryService;
    
    @PostMapping
    @Operation(summary = "Create a new category")
    public ResponseEntity<ItemCategoryDTO> createCategory(@Valid @RequestBody ItemCategoryDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(dto));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update a category")
    public ResponseEntity<ItemCategoryDTO> updateCategory(@PathVariable Long id, 
                                                          @Valid @RequestBody ItemCategoryDTO dto) {
        return ResponseEntity.ok(categoryService.updateCategory(id, dto));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a category")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get category by ID")
    public ResponseEntity<ItemCategoryDTO> getCategory(@PathVariable Long id) {
        return ResponseEntity.ok(categoryService.getCategory(id));
    }
    
    @GetMapping
    @Operation(summary = "Get all categories")
    public ResponseEntity<List<ItemCategoryDTO>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }
}