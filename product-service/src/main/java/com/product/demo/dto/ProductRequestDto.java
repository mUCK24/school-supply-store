package com.product.demo.dto;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.validator.constraints.Length;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductRequestDto {
    public static final String ERROR_MESSAGE_NAME_LENGTH = "the name must be between 1 and 255 characters";
    public static final String ERROR_MESSAGE_IMAGE_EXISTING = "An image is needed";
    public static final String ERROR_MESSAGE_PRICE_EXISTING = "A price is needed";
    public static final String ERROR_MESSAGE_KEYWORDS_EXISTING = "Keywords are needed";
    public static final String ERROR_MESSAGE_QUANTITY_EXISTING = "A quantity is needed";


    @NotBlank
    @Length (max = 255, message = ERROR_MESSAGE_NAME_LENGTH)
    public String name;

    @NotBlank (message = ERROR_MESSAGE_IMAGE_EXISTING)
    public  String image;

    @Positive(message = ERROR_MESSAGE_PRICE_EXISTING)
    public  double price;

    @NotEmpty (message = ERROR_MESSAGE_KEYWORDS_EXISTING)
    private List<String> keywords = new ArrayList<>();

    @PositiveOrZero(message = ERROR_MESSAGE_QUANTITY_EXISTING)
    public int quantity;



    public ProductRequestDto(){

    }

    public ProductRequestDto(@Length(max = 255, message = "the name must be between 1 and 255 characters") String name,
            @NotBlank(message = "An image is needed") String image,
            @NotBlank(message = "A price is needed") @Positive double price,
            @NotBlank(message = "Keywords are needed") List<String> keywords,
            @NotBlank(message = "A quantity is needed") int quantity) {
        this.name = name;
        this.image = image;
        this.price = price;
        this.keywords = keywords;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public double getPrice() {
        return price;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    
    
    
}
