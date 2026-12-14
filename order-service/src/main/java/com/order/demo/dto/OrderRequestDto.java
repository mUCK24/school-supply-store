package com.order.demo.dto;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class OrderRequestDto {

    @NotNull
    private UUID userId;

    @NotEmpty
    @Valid
    private List<OrderProductRequestDto> products;

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public List<OrderProductRequestDto> getProducts() {
        return products;
    }

    public void setProducts(List<OrderProductRequestDto> products) {
        this.products = products;
    }
}