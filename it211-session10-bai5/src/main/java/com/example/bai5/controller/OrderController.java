package com.example.bai5.controller;

import com.example.bai5.service.InventoryService;
import com.example.bai5.service.OrderService;
import com.example.bai5.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    @PostMapping("/checkout")
    public String checkout(@RequestBody String orderCode, Double amount) {
        orderService.createOrder(orderCode);
        paymentService.payment(orderCode);
        inventoryService.decreaseStock(orderCode);
        return "SUCCESS";
    }
}
