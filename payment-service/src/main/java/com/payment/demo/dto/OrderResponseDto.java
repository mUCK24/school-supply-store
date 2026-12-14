package com.payment.demo.dto;

import java.util.UUID;

public class OrderResponseDto {

    private UUID id;
    private UUID userId;
    private String status;
    private double totalAmount;

    public OrderResponseDto() {

    }

    public OrderResponseDto(UUID id, UUID userId, String status, double totalAmount) {
        this.id = id;
        this.userId = userId;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
