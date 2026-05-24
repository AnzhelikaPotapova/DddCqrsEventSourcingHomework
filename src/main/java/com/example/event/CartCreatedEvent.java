package com.example.event;

import java.time.LocalDateTime;

public class CartCreatedEvent implements DomainEvent {
    public final String cartId;
    public final String customerId;
    public final LocalDateTime createdAt = LocalDateTime.now();

    public CartCreatedEvent(String cartId, String customerId) {
        this.cartId = cartId;
        this.customerId = customerId;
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