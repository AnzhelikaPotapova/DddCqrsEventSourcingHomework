package com.example.projection;

import com.example.event.DomainEvent;
import com.example.event.OrderCreatedEvent;

import java.util.LinkedHashMap;
import java.util.Map;

public class OrderProjection {
    private final Map<String, String> orders = new LinkedHashMap<>();

    public void apply(DomainEvent event) {
        if (event instanceof OrderCreatedEvent) {
            OrderCreatedEvent orderEvent = (OrderCreatedEvent) event;
            orders.put(
                    orderEvent.orderId,
                    "customerId=" + orderEvent.customerId + ", products=" + orderEvent.products
            );
        }
    }

    public void printOrders() {
        System.out.println("Проекция заказов:");
        orders.forEach((id, val) -> System.out.println(id + ": " + val));
    }
}