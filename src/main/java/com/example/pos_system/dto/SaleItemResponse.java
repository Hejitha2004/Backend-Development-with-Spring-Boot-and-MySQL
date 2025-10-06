package com.example.pos_system.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@Builder
public class SaleItemResponse {
    private String itemName;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
}