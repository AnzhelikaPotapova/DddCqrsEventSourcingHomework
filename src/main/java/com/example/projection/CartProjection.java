package com.example.projection;

import com.example.event.CartCreatedEvent;
import com.example.event.DomainEvent;
import com.example.event.ProductAddedToCartEvent;
import com.example.event.ProductRemovedFromCartEvent;

import java.util.LinkedHashMap;
import java.util.Map;

public class CartProjection {
    private final Map<String, Map<String, Integer>> carts = new LinkedHashMap<>();

    public void apply(DomainEvent event) {
        if (event instanceof CartCreatedEvent) {
            CartCreatedEvent cartEvent = (CartCreatedEvent) event;
            carts.put(cartEvent.cartId, new LinkedHashMap<>());
        }

        if (event instanceof ProductAddedToCartEvent) {
            ProductAddedToCartEvent addedEvent = (ProductAddedToCartEvent) event;
            Map<String, Integer> cart = carts.get(addedEvent.cartId);
            cart.merge(addedEvent.productId, addedEvent.quantity, Integer::sum);
        }

        if (event instanceof ProductRemovedFromCartEvent) {
            ProductRemovedFromCartEvent removedEvent = (ProductRemovedFromCartEvent) event;
            Map<String, Integer> cart = carts.get(removedEvent.cartId);
            cart.remove(removedEvent.productId);
        }
    }

    public void printCart(String cartId) {
        System.out.println("Проекция корзины " + cartId + ": " + carts.get(cartId));
    }
}