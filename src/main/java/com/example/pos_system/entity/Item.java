package com.example.pos_system.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String description;
    
    @Column(nullable = false)
    private BigDecimal price;
    
    @Column(unique = true)
    private String barcode;
    
    @ManyToOne
    @JoinColumn(name = "category_id")
    private ItemCategory category;
    
    @OneToOne(mappedBy = "item", cascade = CascadeType.ALL)
    private Stock stock;
}