package com.payment.demo.client;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.payment.demo.dto.OrderResponseDto;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://order-service")
                .build();
    }

    public OrderResponseDto getOrder(UUID orderId) {
        return restClient.get()
                .uri("/api/v1/orders/{id}", orderId)
                .retrieve()
                .body(OrderResponseDto.class);
    }

    public void markPaid(UUID orderId) {
        restClient.post()
                .uri("/api/v1/orders/mark-paid/{id}", orderId)
                .retrieve()
                .toBodilessEntity();
    }
}
