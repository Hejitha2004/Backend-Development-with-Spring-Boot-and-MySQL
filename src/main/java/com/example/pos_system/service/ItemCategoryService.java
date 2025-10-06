package com.example.pos_system.service;

import com.example.pos_system.dto.ItemCategoryDTO;
import com.example.pos_system.entity.ItemCategory;
import com.example.pos_system.repository.ItemCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemCategoryService {
    
    private final ItemCategoryRepository categoryRepository;
    
    public ItemCategoryDTO createCategory(ItemCategoryDTO dto) {
        if (categoryRepository.existsByName(dto.getName())) {
            throw new RuntimeException("Category already exists");
        }
        
        ItemCategory category = ItemCategory.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        
        category = categoryRepository.save(category);
        return toDTO(category);
    }
    
    public ItemCategoryDTO updateCategory(Long id, ItemCategoryDTO dto) {
        ItemCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        
        category = categoryRepository.save(category);
        return toDTO(category);
    }
    
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found");
        }
        categoryRepository.deleteById(id);
    }
    
    public ItemCategoryDTO getCategory(Long id) {
        ItemCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return toDTO(category);
    }
    
    public List<ItemCategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    private ItemCategoryDTO toDTO(ItemCategory category) {
        ItemCategoryDTO dto = new ItemCategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }
}