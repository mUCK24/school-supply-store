package com.product.demo.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;


@Entity 
@Table (name = "products")
public class Product {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.UUID)
    @Column (name = "id" , updatable = false , nullable = false)
    private  UUID id;

    @Column (name = "name" , updatable = true , nullable = false)
    private  String name;

    

    @Column (name = "image_url" , updatable = true , nullable = false)
    private  String image;

    @Column (name = "price" , updatable = true , nullable = false)
    @Positive
    private  double price;

    @ElementCollection
    @CollectionTable (
        name = "product_keywords",
        joinColumns = @JoinColumn(name = "product_id")
    )
    @Column (name = "keywords" , updatable = true , nullable = false)
    private List<String> keywords = new ArrayList<>();

    @Column (name = "quantity" , updatable = true , nullable = false)
    private int quantity;

    public Product(){

    }

    public Product(UUID id, String name,  String image, double price, List<String> keywords,
            int quantity) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.price = price;
        this.keywords = keywords;
        this.quantity = quantity;
    }

    public UUID getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Product other = (Product) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name +  ", image=" + image
                + ", price=" + price + ", keywords=" + keywords + ", quantity=" + quantity + "]";
    }

    

}
