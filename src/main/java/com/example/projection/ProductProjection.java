package com.example.projection;

import com.example.event.DomainEvent;
import com.example.event.ProductCreatedEvent;

import java.util.LinkedHashMap;
import java.util.Map;

public class ProductProjection {
    private final Map<String, String> products = new LinkedHashMap<>();

    public void apply(DomainEvent event) {
        if (event instanceof ProductCreatedEvent) {
            ProductCreatedEvent productEvent = (ProductCreatedEvent) event;
            products.put(productEvent.productId, productEvent.name + " — " + productEvent.price + " руб.");
        }
    }

    public void printProducts() {
        System.out.println("Проекция товаров:");
        products.forEach((id, val) -> System.out.println(id + ": " + val));
    }
}