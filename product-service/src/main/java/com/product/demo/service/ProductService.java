package com.product.demo.service;

import java.util.Map;
import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.product.demo.dto.ProductResponseDto;
import com.product.demo.repository.ProductRepository;
import com.product.demo.dto.ErrorResponseDto;
import com.product.demo.dto.ProductRequestDto;
import com.product.demo.entity.Product;

@Service
public class ProductService {
    final ProductRepository productRepository ;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private ErrorResponseDto createError(int status, String message, String field, String error) {
        return new ErrorResponseDto(status, message, Map.of(field, error));
    }

    public Object getAllProductsDto() {

        try {
            return productRepository.findAll()
                .stream()
                .map(product -> new ProductResponseDto(product.getId(), product.getName(), product.getPrice(), product.getImage(), product.getKeywords(), product.getQuantity()))
                .toList();

        } catch (Exception e) {
            return createError(500, "Failed to retrieve products", "server", "Internal server error");
        }
    }
    public Object createProduct(ProductRequestDto dto) {

        try {
            Product product = new Product();

            product.setName(dto.getName());
            product.setImage(dto.getImage());
            product.setPrice(dto.getPrice());
            product.setKeywords(dto.getKeywords());
            product.setQuantity(dto.getQuantity());

            Product savedProduct = productRepository.save(product);

            return new ProductResponseDto(savedProduct.getId(), savedProduct.getName(), savedProduct.getPrice(), savedProduct.getImage(), savedProduct.getKeywords(), savedProduct.getQuantity());

        } catch (DataIntegrityViolationException e) {
            return createError(409, "Product conflict", "product", "Product violates a database constraint");

        } catch (Exception e) {
            return createError(500, "Failed to create product", "server", "Internal server error");
        }
    }
    public Object deleteProduct(UUID id) {
        try {
            if (!productRepository.existsById(id)) {
                return createError(404, "Product not found", "id", "Product does not exist");
            }

            productRepository.deleteById(id);

            return "Deleted successfully";

        } catch (Exception e) {
            return createError(500, "Failed to delete product", "server", "Internal server error");
        }
    }

    public Object updateProduct(
        @PathVariable UUID id,
        @RequestBody Product updatedProduct
    ){
        try {
            Product product = productRepository.findById(id)
                .orElse(null);

            if (product == null) {
                return createError(404, "Product not found", "id", "Product does not exist");
            }

            product.setName(updatedProduct.getName());
            product.setImage(updatedProduct.getImage());
            product.setPrice(updatedProduct.getPrice());
            product.setKeywords(updatedProduct.getKeywords());
            product.setQuantity(updatedProduct.getQuantity());

            return productRepository.save(product);

        } catch (DataIntegrityViolationException e) {
            return createError(409, "Product conflict", "product", "Product violates a database constraint");

        } catch (Exception e) {
            return createError(500, "Failed to update product", "server", "Internal server error");
        }
    }
    public Object getProduct(UUID id) {
        try {
            Product product = productRepository.findById(id)
                .orElse(null);

            if (product == null) {
                return createError(404, "Product not found", "id", "Product does not exist");
            }

            return new ProductResponseDto(product.getId(), product.getName(), product.getPrice(), product.getImage(), product.getKeywords(), product.getQuantity());

        } catch (Exception e) {
            return createError(500, "Failed to retrieve product", "server", "Internal server error");
        }
    }
    
}
