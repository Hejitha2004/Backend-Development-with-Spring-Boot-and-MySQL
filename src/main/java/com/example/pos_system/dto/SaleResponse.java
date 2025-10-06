package com.example.pos_system.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class SaleResponse {
    private Long id;
    private String invoiceNumber;
    private List<SaleItemResponse> items;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal changeAmount;
    private LocalDateTime saleDate;
    private String cashierName;
}