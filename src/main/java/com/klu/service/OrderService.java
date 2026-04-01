package com.klu.service;

import com.klu.model.Order;
import com.klu.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public Order placeOrder(Long productId, String email) {
        Order order = new Order();
        order.setProductId(productId);
        order.setCustomerEmail(email);
        return repo.save(order);
    }
    public List <Order> getOrdersByEmail(String email) {
        return repo.findByCustomerEmail(email);
    }
    public List<Order> getAllOrders() {
        return repo.findAll();
    }
    
}