package com.example.domain;

import com.example.event.OrderCreatedEvent;

import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    private String id;
    private String customerId;
    private final Map<String, Integer> products = new LinkedHashMap<>();

    public void apply(OrderCreatedEvent event) {
        this.id = event.orderId;
        this.customerId = event.customerId;
        this.products.clear();
        this.products.putAll(event.products);
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Map<String, Integer> getProducts() {
        return products;
    }
}