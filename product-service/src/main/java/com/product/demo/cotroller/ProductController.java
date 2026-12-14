package com.product.demo.cotroller;



import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.demo.dto.ErrorResponseDto;
import com.product.demo.dto.ProductRequestDto;
import com.product.demo.entity.Product;
import com.product.demo.service.ProductService;

import jakarta.validation.Valid;






@RequestMapping("/api/v1/products")
@RestController 
public class ProductController {
    
    final ProductService productService;

    
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String homePage(){
        return "home page product";
    }

    @GetMapping("/all-products")
    public Object getAllProducts() {
        return productService.getAllProductsDto();
    }
    

    @PostMapping("/add-product")
    public Object createProduct(
            @Valid @RequestBody ProductRequestDto dto,
            @RequestHeader(value = "X-User-Role", required = false) String role) {

        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can add products", null);
        }
        return productService.createProduct(dto);
    }

    
    

    @PostMapping("/delete-product/{id}")
    public Object deleteProduct(@PathVariable UUID id,
            @RequestHeader(value = "X-User-Role", required = false) String role) {
        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can delete products", null);
        }
        return productService.deleteProduct(id);
    }


    @PostMapping("/update-product/{id}")
    public Object updateProduct(@PathVariable UUID id,
        @RequestBody Product updatedProduct,
        @RequestHeader(value = "X-User-Role", required = false) String role)
    {
        if (!"ADMIN".equals(role)) {
            return new ErrorResponseDto(403, "Only admin can update products", null);
        }
        
        System.out.println("Received quantity: " + updatedProduct.getQuantity());

        Object result = productService.updateProduct(id, updatedProduct);

        System.out.println("Update result: " + result);

        return result;
    }
    @GetMapping("/{id}")
    public Object getProduct(@PathVariable UUID id) {
        return productService.getProduct(id);
    }
    
}
