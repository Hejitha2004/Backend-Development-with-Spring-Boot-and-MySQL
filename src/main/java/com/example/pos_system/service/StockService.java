package com.example.pos_system.service;

import com.example.pos_system.dto.StockDTO;
import com.example.pos_system.entity.Item;
import com.example.pos_system.entity.Stock;
import com.example.pos_system.repository.ItemRepository;
import com.example.pos_system.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockService {
    
    private final StockRepository stockRepository;
    private final ItemRepository itemRepository;
    
    @Transactional
    public StockDTO createStock(StockDTO dto) {
        Item item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));
        
        if (stockRepository.findByItemId(dto.getItemId()).isPresent()) {
            throw new RuntimeException("Stock already exists for this item");
        }
        
        Stock stock = Stock.builder()
                .item(item)
                .quantity(dto.getQuantity())
                .minQuantity(dto.getMinQuantity())
                .build();
        
        stock = stockRepository.save(stock);
        return toDTO(stock);
    }
    
    @Transactional
    public StockDTO updateStock(Long id, StockDTO dto) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock not found"));
        
        stock.setQuantity(dto.getQuantity());
        stock.setMinQuantity(dto.getMinQuantity());
        
        stock = stockRepository.save(stock);
        return toDTO(stock);
    }
    
    @Transactional
    public StockDTO adjustStock(Long itemId, Integer quantity) {
        Stock stock = stockRepository.findByItemId(itemId)
                .orElseThrow(() -> new RuntimeException("Stock not found for item"));
        
        int newQuantity = stock.getQuantity() + quantity;
        if (newQuantity < 0) {
            throw new RuntimeException("Insufficient stock");
        }
        
        stock.setQuantity(newQuantity);
        stock = stockRepository.save(stock);
        return toDTO(stock);
    }
    
    public StockDTO getStockByItemId(Long itemId) {
        Stock stock = stockRepository.findByItemId(itemId)
                .orElseThrow(() -> new RuntimeException("Stock not found"));
        return toDTO(stock);
    }
    
    public List<StockDTO> getAllStocks() {
        return stockRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<StockDTO> getLowStockItems() {
        return stockRepository.findAll().stream()
                .filter(stock -> stock.getMinQuantity() != null && 
                                stock.getQuantity() <= stock.getMinQuantity())
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    private StockDTO toDTO(Stock stock) {
        StockDTO dto = new StockDTO();
        dto.setId(stock.getId());
        dto.setItemId(stock.getItem().getId());
        dto.setItemName(stock.getItem().getName());
        dto.setQuantity(stock.getQuantity());
        dto.setMinQuantity(stock.getMinQuantity());
        return dto;
    }
}
