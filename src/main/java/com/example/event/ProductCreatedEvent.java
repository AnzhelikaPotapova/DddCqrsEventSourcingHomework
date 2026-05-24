package com.example.event;

import java.time.LocalDateTime;

public class ProductCreatedEvent implements DomainEvent {
    public final String productId;
    public final String name;
    public final double price;
    public final LocalDateTime createdAt = LocalDateTime.now();

    public ProductCreatedEvent(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    @Override
    public String getAggregateId() {
        return productId;
    }

    @Override
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}