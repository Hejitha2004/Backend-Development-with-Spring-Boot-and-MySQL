package com.example.pos_system.service;

import com.example.pos_system.dto.ItemDTO;
import com.example.pos_system.entity.Item;
import com.example.pos_system.entity.ItemCategory;
import com.example.pos_system.repository.ItemCategoryRepository;
import com.example.pos_system.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemService {
    
    private final ItemRepository itemRepository;
    private final ItemCategoryRepository categoryRepository;
    
    public ItemDTO createItem(ItemDTO dto) {
        if (dto.getBarcode() != null && itemRepository.existsByBarcode(dto.getBarcode())) {
            throw new RuntimeException("Barcode already exists");
        }
        
        ItemCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        Item item = Item.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .barcode(dto.getBarcode())
                .category(category)
                .build();
        
        item = itemRepository.save(item);
        return toDTO(item);
    }
    
    public ItemDTO updateItem(Long id, ItemDTO dto) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        
        if (dto.getBarcode() != null && 
            !dto.getBarcode().equals(item.getBarcode()) &&
            itemRepository.existsByBarcode(dto.getBarcode())) {
            throw new RuntimeException("Barcode already exists");
        }
        
        ItemCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setBarcode(dto.getBarcode());
        item.setCategory(category);
        
        item = itemRepository.save(item);
        return toDTO(item);
    }
    
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RuntimeException("Item not found");
        }
        itemRepository.deleteById(id);
    }
    
    public ItemDTO getItem(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        return toDTO(item);
    }
    
    public List<ItemDTO> getAllItems() {
        return itemRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<ItemDTO> getItemsByCategory(Long categoryId) {
        return itemRepository.findByCategoryId(categoryId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    private ItemDTO toDTO(Item item) {
        ItemDTO dto = new ItemDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setPrice(item.getPrice());
        dto.setBarcode(item.getBarcode());
        dto.setCategoryId(item.getCategory().getId());
        dto.setCategoryName(item.getCategory().getName());
        return dto;
    }
}