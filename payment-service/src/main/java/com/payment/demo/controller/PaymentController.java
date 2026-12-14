package com.payment.demo.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payment.demo.dto.ErrorResponseDto;
import com.payment.demo.dto.PaymentRequestDto;
import com.payment.demo.service.PaymentService;

import jakarta.validation.Valid;

@RequestMapping("/api/v1/payments")
@RestController
public class PaymentController {

    final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/pay")
    public Object pay(
            @Valid @RequestBody PaymentRequestDto dto,
            @RequestHeader(value = "X-User-Id", required = false) UUID userId,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (userId == null) {
            return new ErrorResponseDto(401, "Please login first", null);
        }
        if (!"CUSTOMER".equals(role)) {
            return new ErrorResponseDto(403, "Only customers can pay", null);
        }
        return paymentService.pay(dto, userId);
    }

    @GetMapping("/my-payments")
    public Object getMyPayments(
            @RequestHeader(value = "X-User-Id", required = false) UUID userId,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (userId == null) {
            return new ErrorResponseDto(401, "Please login first", null);
        }
        if (!"CUSTOMER".equals(role)) {
            return new ErrorResponseDto(403, "Only customers can see their payments", null);
        }
        return paymentService.getMyPayments(userId);
    }

    @GetMapping("/all-payments")
    public Object getAllPayments(
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can see all payments", null);
        }
        return paymentService.getAllPayments();
    }

    @PostMapping("/refund/{id}")
    public Object refund(@PathVariable UUID id,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can refund payments", null);
        }
        return paymentService.refund(id);
    }
}
