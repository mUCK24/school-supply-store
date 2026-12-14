package com.payment.demo.dto;

import java.util.UUID;

import com.payment.demo.entity.PaymentMethod;

import jakarta.validation.constraints.NotNull;

public class PaymentRequestDto {
    public static final String ERROR_MESSAGE_ORDER_EXISTING = "Order id is required";
    public static final String ERROR_MESSAGE_METHOD_EXISTING = "Payment method is required";

    @NotNull(message = ERROR_MESSAGE_ORDER_EXISTING)
    private UUID orderId;

    @NotNull(message = ERROR_MESSAGE_METHOD_EXISTING)
    private PaymentMethod method;

    public PaymentRequestDto() {

    }

    public PaymentRequestDto(UUID orderId, PaymentMethod method) {
        this.orderId = orderId;
        this.method = method;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }
}
