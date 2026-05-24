package com.example.event;

import java.time.LocalDateTime;

public class ProductRemovedFromCartEvent implements DomainEvent {
    public final String cartId;
    public final String productId;
    public final LocalDateTime createdAt = LocalDateTime.now();

    public ProductRemovedFromCartEvent(String cartId, String productId) {
        this.cartId = cartId;
        this.productId = productId;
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