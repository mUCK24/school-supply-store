package com.order.demo.client;

import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.order.demo.dto.ProductResponseDto;

@Component
public class ProductClient {

    private final RestClient restClient;

    public ProductClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://product-service")
                .build();
    }

    public ProductResponseDto getProduct(UUID productId) {

        return restClient.get()
                .uri("/api/v1/products/{id}", productId)
                .retrieve()
                .body(ProductResponseDto.class);
    }

    public ProductResponseDto updateProduct(
        UUID productId,
        ProductResponseDto product) {

        System.out.println("Sending product update...");
        System.out.println("Product ID: " + productId);
        System.out.println("New quantity: " + product.getQuantity());

        ProductResponseDto updatedProduct = restClient.post()
                .uri("/api/v1/products/update-product/{id}", productId)
                .header("X-User-Role", "ADMIN")
                .body(product)
                .retrieve()
                .body(ProductResponseDto.class);

        System.out.println("Updated quantity returned: "
                + updatedProduct.getQuantity());

        return updatedProduct;
    }
}