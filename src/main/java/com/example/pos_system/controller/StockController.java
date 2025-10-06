package com.example.pos_system.controller;

import com.example.pos_system.dto.StockDTO;
import com.example.pos_system.service.StockService;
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
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Stock", description = "Stock Management APIs")
public class StockController {
    
    private final StockService stockService;
    
    @PostMapping
    @Operation(summary = "Create stock for an item")
    public ResponseEntity<StockDTO> createStock(@Valid @RequestBody StockDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockService.createStock(dto));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update stock")
    public ResponseEntity<StockDTO> updateStock(@PathVariable Long id, 
                                               @Valid @RequestBody StockDTO dto) {
        return ResponseEntity.ok(stockService.updateStock(id, dto));
    }
    
    @PatchMapping("/adjust/{itemId}")
    @Operation(summary = "Adjust stock quantity (positive to add, negative to reduce)")
    public ResponseEntity<StockDTO> adjustStock(@PathVariable Long itemId, 
                                               @RequestParam Integer quantity) {
        return ResponseEntity.ok(stockService.adjustStock(itemId, quantity));
    }
    
    @GetMapping("/item/{itemId}")
    @Operation(summary = "Get stock by item ID")
    public ResponseEntity<StockDTO> getStockByItemId(@PathVariable Long itemId) {
        return ResponseEntity.ok(stockService.getStockByItemId(itemId));
    }
    
    @GetMapping
    @Operation(summary = "Get all stocks")
    public ResponseEntity<List<StockDTO>> getAllStocks() {
        return ResponseEntity.ok(stockService.getAllStocks());
    }
    
    @GetMapping("/low-stock")
    @Operation(summary = "Get low stock items")
    public ResponseEntity<List<StockDTO>> getLowStockItems() {
        return ResponseEntity.ok(stockService.getLowStockItems());
    }
}