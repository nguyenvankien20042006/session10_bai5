package com.example.bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {
    public void decreaseStock(String orderCode) {
        log.info("Decrease stock for: {}", orderCode);
        throw new RuntimeException("Inventory Update Failed");
    }
}
