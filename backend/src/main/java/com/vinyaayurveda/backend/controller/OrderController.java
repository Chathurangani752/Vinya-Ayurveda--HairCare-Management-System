package com.vinyaayurveda.backend.controller;

import com.vinyaayurveda.backend.model.Order;
import com.vinyaayurveda.backend.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
        if (order.getCustomerEmail() == null || order.getCustomerEmail().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Please login before placing an order."));
        }
        if (order.getItemsSummary() == null || order.getItemsSummary().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Cart is empty."));
        }
        if (order.getPaymentMethod() == null || order.getPaymentMethod().isBlank()) {
            order.setPaymentMethod("Cash on Delivery");
        }
        order.setCustomerEmail(order.getCustomerEmail().trim().toLowerCase());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());
        Order saved = orderRepository.save(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Order> getOrdersByEmail(@RequestParam String email) {
        return orderRepository.findByCustomerEmailOrderByOrderDateDesc(email.trim().toLowerCase());
    }
}