package com.order.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.order.demo.client.ProductClient;
import com.order.demo.dto.*;
import com.order.demo.entity.Order;
import com.order.demo.entity.OrderItem;
import com.order.demo.entity.OrderStatus;
import com.order.demo.Repository.OrderRepository;
import com.order.demo.Repository.OrderItemRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductClient productClient;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            ProductClient productClient) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productClient = productClient;
    }

    @Transactional
    public Order makeOneOrder(OrderRequestDto request) {

        double total = 0;

        Order order = new Order();

        order.setUserId(request.getUserId());
        order.setTotalAmount(0.0);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());

        order = orderRepository.save(order);

        for (OrderProductRequestDto item : request.getProducts()) {

            ProductResponseDto product =
                    productClient.getProduct(item.getProductId());

            System.out.println("Returned ID: " + product.getId());
            System.out.println("Returned price: " + product.getPrice());
            System.out.println("Returned quantity: " + product.getQuantity());
            System.out.println("Requested quantity: " + item.getQuantity());

            if (product.getQuantity() < item.getQuantity()) {
                throw new RuntimeException(
                    "Insufficient stock for product: " + product.getId()
                );
            }

            product.setQuantity(product.getQuantity() - item.getQuantity());

            productClient.updateProduct(product.getId(), product);

            total += product.getPrice() * item.getQuantity();

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(order.getId());
            orderItem.setProductId(product.getId());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setUnitPrice(product.getPrice());

            orderItemRepository.save(orderItem);
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    public Order cancelOrder(UUID orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new RuntimeException("Order is already cancelled");
        }

        if (order.getStatus() == OrderStatus.PAID) {
            throw new RuntimeException("Order is already paid");
        }

        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);

        for (OrderItem item : items) {

            ProductResponseDto product =
                    productClient.getProduct(item.getProductId());

            product.setQuantity(
                    product.getQuantity() + item.getQuantity()
            );

            productClient.updateProduct(product.getId(), product);
        }

        order.setStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }

    

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrder(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order markPaid(UUID orderId) {

        Order order = getOrder(orderId);

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Only a pending order can be paid");
        }

        order.setStatus(OrderStatus.PAID);
        order.setUpdatedAt(LocalDateTime.now());

        return orderRepository.save(order);
    }
}