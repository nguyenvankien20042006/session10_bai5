package com.example.bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {
    public void payment(String orderCode) {
        log.info("Payment success for: {}", orderCode);
    }
}
