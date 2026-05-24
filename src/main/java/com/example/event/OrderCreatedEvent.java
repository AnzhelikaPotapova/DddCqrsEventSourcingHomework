package com.example.event;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class OrderCreatedEvent implements DomainEvent {
    public final String orderId;
    public final String customerId;
    public final Map<String, Integer> products;
    public final LocalDateTime createdAt = LocalDateTime.now();

    public OrderCreatedEvent(String orderId, String customerId, Map<String, Integer> products) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.products = new LinkedHashMap<>(products);
    }

    @Override
    public String getAggregateId() {
        return orderId;
    }

    @Override
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}