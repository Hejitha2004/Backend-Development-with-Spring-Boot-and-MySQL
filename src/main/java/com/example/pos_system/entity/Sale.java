package com.example.pos_system.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "sales")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String invoiceNumber;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
    private List<SaleItem> saleItems;
    
    @Column(nullable = false)
    private BigDecimal totalAmount;
    
    private BigDecimal paidAmount;
    
    private BigDecimal changeAmount;
    
    private LocalDateTime saleDate;
    
    @PrePersist
    public void prePersist() {
        saleDate = LocalDateTime.now();
        generateInvoiceNumber();
    }
    
    private void generateInvoiceNumber() {
        invoiceNumber = "INV-" + System.currentTimeMillis();
    }
}