package com.order.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.order.demo.dto.OrderRequestDto;
import com.order.demo.entity.Order;
import com.order.demo.service.OrderService;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;




@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    
    private final OrderService orderService;
    
    @GetMapping
    public String home() {
        return "welcome page order";
    }


    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place-order")
    public ResponseEntity<Object> createOrder(@RequestBody OrderRequestDto request,
            @RequestHeader(value = "X-User-Role", required = false) String role) {
        if (!"CUSTOMER".equals(role)) {
            return ResponseEntity.status(403).body("Only customers can place orders");
        }
        return ResponseEntity.ok(orderService.makeOneOrder(request));
    }

    @PostMapping("/cancel/{orderId}")
    public ResponseEntity<Object> cancelOrder(
            @PathVariable UUID orderId,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (!"CUSTOMER".equals(role)) {
            return ResponseEntity.status(403).body("Only customers can cancel orders");
        }

        return ResponseEntity.ok(
                orderService.cancelOrder(orderId)
        );
    }

    @GetMapping("/get-all-orders")
    public ResponseEntity<Object> getAllOrders(
            @RequestHeader(value = "X-User-Role", required = false) String role) {
        if (!"ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Only admin can see all orders");
        }
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable UUID id) {
        return orderService.getOrder(id);
    }

    @PostMapping("/mark-paid/{id}")
    public Order markPaid(@PathVariable UUID id) {
        return orderService.markPaid(id);
    }
    
    

}
