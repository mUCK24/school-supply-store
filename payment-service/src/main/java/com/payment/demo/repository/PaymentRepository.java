package com.payment.demo.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.payment.demo.entity.Payment;
import com.payment.demo.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    List<Payment> findByUserId(UUID userId);

    boolean existsByOrderIdAndStatus(UUID orderId, PaymentStatus status);
}
