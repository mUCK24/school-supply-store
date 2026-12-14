package com.product.demo.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ProductResponseDto {
    
    public UUID id;
    public String name;
    public  double price;
    public   String image;
    public  List<String> keywords = new ArrayList<>();
    public  int quantity;


    public ProductResponseDto(){

    }

    public ProductResponseDto(UUID id, String name, double price, String image, List<String> keywords, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.keywords = keywords;
        this.quantity = quantity;
    }
    
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public String getImage() {
        return image;
    }
    public List<String> getKeywords() {
        return keywords;
    }
    public int getQuantity() {
        return quantity;
    }

    
   
}
