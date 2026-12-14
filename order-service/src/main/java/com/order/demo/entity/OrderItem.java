package com.order.demo.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;


@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "id" , updatable = false , nullable = false)
    private UUID id;

    @Column (name = "order_id" , updatable = false , nullable = false)
    private UUID orderId;

    @Column (name = "product_id" , updatable = false , nullable = false)
    private UUID productId;

    @Column(name = "quantity" , updatable = true , nullable = false)
    @PositiveOrZero
    private int quantity;

    @Column(name = "unit_price" , updatable = true , nullable = false)
    @Positive
    private double unitPrice;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getOrderId() {
        return orderId;
    }

    public void setOrderId(UUID orderId) {
        this.orderId = orderId;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }


    
}
