package com.example.domain;

import com.example.event.CartCreatedEvent;
import com.example.event.ProductAddedToCartEvent;
import com.example.event.ProductRemovedFromCartEvent;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private String id;
    private String customerId;
    private final Map<String, Integer> products = new LinkedHashMap<>();

    public void apply(CartCreatedEvent event) {
        this.id = event.cartId;
        this.customerId = event.customerId;
    }

    public void apply(ProductAddedToCartEvent event) {
        products.merge(event.productId, event.quantity, Integer::sum);
    }

    public void apply(ProductRemovedFromCartEvent event) {
        products.remove(event.productId);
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