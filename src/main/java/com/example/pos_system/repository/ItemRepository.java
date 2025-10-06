package com.example.pos_system.repository;

import com.example.pos_system.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    Optional<Item> findByBarcode(String barcode);
    List<Item> findByCategoryId(Long categoryId);
    Boolean existsByBarcode(String barcode);
}
