package com.order.demo.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.order.demo.entity.Order;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}