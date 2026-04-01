package com.klu.controller;

import com.klu.model.Order;
import com.klu.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/{productId}")
    public Order placeOrder(@PathVariable Long productId) {
        return service.placeOrder(productId, "test@gmail.com");
    }
    @GetMapping("/my")
    public List<Order> myOrders() {
        return service.getOrdersByEmail("test@gmail.com");
    }
    @GetMapping
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }
}

