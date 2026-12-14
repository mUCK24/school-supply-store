package com.payment.demo.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.payment.demo.entity.PaymentMethod;
import com.payment.demo.entity.PaymentStatus;

public class PaymentResponseDto {

    private UUID id;
    private UUID orderId;
    private UUID userId;
    private double amount;
    private PaymentMethod method;
    private PaymentStatus status;
    private LocalDateTime createdAt;

    public PaymentResponseDto() {

    }

    public PaymentResponseDto(UUID id, UUID orderId, UUID userId, double amount,
            PaymentMethod method, PaymentStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.orderId = orderId;
        this.userId = userId;
        this.amount = amount;
        this.method = method;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public UUID getUserId() {
        return userId;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
