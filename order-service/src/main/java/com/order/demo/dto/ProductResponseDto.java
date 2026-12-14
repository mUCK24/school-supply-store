package com.order.demo.dto;

import java.util.List;
import java.util.UUID;

public class ProductResponseDto {

    private UUID id;
    private String name;
    private double price;
    private int quantity;
    private String image;
    private List<String> keywords;

    public ProductResponseDto() {}

    

    public String getImage() {
        return image;
    }



    public void setImage(String image) {
        this.image = image;
    }



    public List<String> getKeywords() {
        return keywords;
    }



    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }



    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}