package com.example.domain;

import com.example.event.ProductCreatedEvent;

public class Product {
    private String id;
    private String name;
    private double price;

    public Product() {
    }

    public void apply(ProductCreatedEvent event) {
        this.id = event.productId;
        this.name = event.name;
        this.price = event.price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}