package com.example.pos_system.service;

import com.example.pos_system.dto.*;
import com.example.pos_system.entity.*;
import com.example.pos_system.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SaleService {
    
    private final SaleRepository saleRepository;
    private final ItemRepository itemRepository;
    private final StockRepository stockRepository;
    private final UserRepository userRepository;
    private final StockService stockService;
    
    @Transactional
    public SaleResponse createSale(SaleRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Validate stock availability
        for (SaleItemRequest itemRequest : request.getItems()) {
            Stock stock = stockRepository.findByItemId(itemRequest.getItemId())
                    .orElseThrow(() -> new RuntimeException("Stock not found for item"));
            
            if (stock.getQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Insufficient stock for item: " + stock.getItem().getName());
            }
        }
        
        // Create sale
        Sale sale = Sale.builder()
                .user(user)
                .saleItems(new ArrayList<>())
                .build();
        
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        // Create sale items and calculate total
        for (SaleItemRequest itemRequest : request.getItems()) {
            Item item = itemRepository.findById(itemRequest.getItemId())
                    .orElseThrow(() -> new RuntimeException("Item not found"));
            
            BigDecimal subtotal = item.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            
            SaleItem saleItem = SaleItem.builder()
                    .sale(sale)
                    .item(item)
                    .quantity(itemRequest.getQuantity())
                    .unitPrice(item.getPrice())
                    .subtotal(subtotal)
                    .build();
            
            sale.getSaleItems().add(saleItem);
            totalAmount = totalAmount.add(subtotal);
            
            // Update stock
            stockService.adjustStock(item.getId(), -itemRequest.getQuantity());
        }
        
        sale.setTotalAmount(totalAmount);
        sale.setPaidAmount(request.getPaidAmount());
        sale.setChangeAmount(request.getPaidAmount().subtract(totalAmount));
        
        if (sale.getChangeAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Insufficient payment amount");
        }
        
        sale = saleRepository.save(sale);
        
        return toResponse(sale);
    }
    
    public SaleResponse getSale(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sale not found"));
        return toResponse(sale);
    }
    
    public SaleResponse getSaleByInvoiceNumber(String invoiceNumber) {
        Sale sale = saleRepository.findByInvoiceNumber(invoiceNumber)
                .orElseThrow(() -> new RuntimeException("Sale not found"));
        return toResponse(sale);
    }
    
    public List<SaleResponse> getAllSales() {
        return saleRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    private SaleResponse toResponse(Sale sale) {
        List<SaleItemResponse> items = sale.getSaleItems().stream()
                .map(saleItem -> SaleItemResponse.builder()
                        .itemName(saleItem.getItem().getName())
                        .quantity(saleItem.getQuantity())
                        .unitPrice(saleItem.getUnitPrice())
                        .subtotal(saleItem.getSubtotal())
                        .build())
                .collect(Collectors.toList());
        
        return SaleResponse.builder()
                .id(sale.getId())
                .invoiceNumber(sale.getInvoiceNumber())
                .items(items)
                .totalAmount(sale.getTotalAmount())
                .paidAmount(sale.getPaidAmount())
                .changeAmount(sale.getChangeAmount())
                .saleDate(sale.getSaleDate())
                .cashierName(sale.getUser().getUsername())
                .build();
    }
}