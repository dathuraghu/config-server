package com.test.order_service.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class OrderController {

    @GetMapping("/orders")
    public List<Map<String, Object>> getOrders() {
        return List.of(
                Map.of("orderId", 101, "product", "Laptop"),
                Map.of("orderId", 102, "product", "Mobile")
        );
    }
}
