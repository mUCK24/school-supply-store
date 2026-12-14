package com.payment.demo.service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import com.payment.demo.client.OrderClient;
import com.payment.demo.dto.ErrorResponseDto;
import com.payment.demo.dto.OrderResponseDto;
import com.payment.demo.dto.PaymentRequestDto;
import com.payment.demo.dto.PaymentResponseDto;
import com.payment.demo.entity.Payment;
import com.payment.demo.entity.PaymentStatus;
import com.payment.demo.repository.PaymentRepository;

@Service
public class PaymentService {
    final PaymentRepository paymentRepository;
    final OrderClient orderClient;

    public PaymentService(PaymentRepository paymentRepository, OrderClient orderClient) {
        this.paymentRepository = paymentRepository;
        this.orderClient = orderClient;
    }

    private ErrorResponseDto createError(int status, String message, String field, String error) {
        return new ErrorResponseDto(status, message, Map.of(field, error));
    }

    public Object pay(PaymentRequestDto dto, UUID userId) {

        OrderResponseDto order;
        try {
            order = orderClient.getOrder(dto.getOrderId());

        } catch (RestClientResponseException e) {
            return createError(404, "Order not found", "orderId", "Order " + dto.getOrderId() + " does not exist");

        } catch (RestClientException e) {
            return createError(503, "Order service is not available", "server", "Could not reach order-service");
        }

        if (!order.getUserId().equals(userId)) {
            return createError(403, "You are not allowed to do this", "orderId", "This order belongs to another user");
        }

        if (!"PENDING".equals(order.getStatus())) {
            return createError(409, "Only a PENDING order can be paid", "orderId", "This order is " + order.getStatus());
        }

        if (paymentRepository.existsByOrderIdAndStatus(order.getId(), PaymentStatus.PAID)) {
            return createError(409, "This order is already paid", "orderId", "A payment for this order already exists");
        }

        try {
            orderClient.markPaid(order.getId());

            Payment payment = new Payment();

            payment.setOrderId(order.getId());
            payment.setUserId(userId);
            payment.setAmount(order.getTotalAmount());
            payment.setMethod(dto.getMethod());
            payment.setStatus(PaymentStatus.PAID);
            payment.setCreatedAt(LocalDateTime.now());

            Payment savedPayment = paymentRepository.save(payment);

            return new PaymentResponseDto(savedPayment.getId(), savedPayment.getOrderId(), savedPayment.getUserId(), savedPayment.getAmount(), savedPayment.getMethod(), savedPayment.getStatus(), savedPayment.getCreatedAt());

        } catch (RestClientException e) {
            return createError(503, "Order service is not available", "server", "Could not mark the order as paid");

        } catch (Exception e) {
            return createError(500, "Failed to pay", "server", "Internal server error");
        }
    }

    public Object getMyPayments(UUID userId) {

        try {
            return paymentRepository.findByUserId(userId)
                .stream()
                .map(payment -> new PaymentResponseDto(payment.getId(), payment.getOrderId(), payment.getUserId(), payment.getAmount(), payment.getMethod(), payment.getStatus(), payment.getCreatedAt()))
                .toList();

        } catch (Exception e) {
            return createError(500, "Failed to retrieve payments", "server", "Internal server error");
        }
    }

    public Object getAllPayments() {

        try {
            return paymentRepository.findAll()
                .stream()
                .map(payment -> new PaymentResponseDto(payment.getId(), payment.getOrderId(), payment.getUserId(), payment.getAmount(), payment.getMethod(), payment.getStatus(), payment.getCreatedAt()))
                .toList();

        } catch (Exception e) {
            return createError(500, "Failed to retrieve payments", "server", "Internal server error");
        }
    }

    public Object refund(UUID id) {
        try {
            Payment payment = paymentRepository.findById(id)
                .orElse(null);

            if (payment == null) {
                return createError(404, "Payment not found", "id", "Payment does not exist");
            }

            if (payment.getStatus() != PaymentStatus.PAID) {
                return createError(409, "Payment is already refunded", "id", "This payment was refunded before");
            }

            payment.setStatus(PaymentStatus.REFUNDED);

            Payment savedPayment = paymentRepository.save(payment);

            return new PaymentResponseDto(savedPayment.getId(), savedPayment.getOrderId(), savedPayment.getUserId(), savedPayment.getAmount(), savedPayment.getMethod(), savedPayment.getStatus(), savedPayment.getCreatedAt());

        } catch (Exception e) {
            return createError(500, "Failed to refund payment", "server", "Internal server error");
        }
    }
}
