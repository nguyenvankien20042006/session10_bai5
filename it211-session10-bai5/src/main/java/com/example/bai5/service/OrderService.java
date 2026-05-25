package com.example.bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {
    public void createOrder(String orderCode) {
        log.info("Create order: {}", orderCode);
    }
}
