package com.example.event;

import java.time.LocalDateTime;

public class ProductAddedToCartEvent implements DomainEvent {
    public final String cartId;
    public final String customerId;
    public final String productId;
    public final int quantity;
    public final LocalDateTime createdAt = LocalDateTime.now();

    public ProductAddedToCartEvent(String cartId, String customerId, String productId, int quantity) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
    }

    @Override
    public String getAggregateId() {
        return cartId;
    }

    @Override
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}