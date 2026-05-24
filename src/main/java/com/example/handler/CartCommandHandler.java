package com.example.handler;

import com.example.command.AddProductToCartCommand;
import com.example.command.CreateCartCommand;
import com.example.command.RemoveProductFromCartCommand;
import com.example.event.CartCreatedEvent;
import com.example.event.DomainEvent;
import com.example.event.ProductAddedToCartEvent;
import com.example.event.ProductRemovedFromCartEvent;
import com.example.store.EventStore;

public class CartCommandHandler {
    private final EventStore eventStore;

    public CartCommandHandler(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void handle(CreateCartCommand command) {
        eventStore.save(new CartCreatedEvent(command.cartId, command.customerId));
    }

    public void handle(AddProductToCartCommand command) {
        if (command.quantity <= 0) {
            throw new IllegalArgumentException("Количество товара должно быть больше нуля");
        }

        eventStore.save(new ProductAddedToCartEvent(
                command.cartId,
                command.customerId,
                command.productId,
                command.quantity
        ));
    }

    public void handle(RemoveProductFromCartCommand command) {
        boolean productExistsInCart = false;

        for (DomainEvent event : eventStore.getEvents(command.cartId)) {
            if (event instanceof ProductAddedToCartEvent) {
                ProductAddedToCartEvent addedEvent = (ProductAddedToCartEvent) event;

                if (addedEvent.productId.equals(command.productId)) {
                    productExistsInCart = true;
                }
            }

            if (event instanceof ProductRemovedFromCartEvent) {
                ProductRemovedFromCartEvent removedEvent = (ProductRemovedFromCartEvent) event;

                if (removedEvent.productId.equals(command.productId)) {
                    productExistsInCart = false;
                }
            }
        }

        if (!productExistsInCart) {
            throw new IllegalArgumentException("Товара нет в корзине");
        }

        eventStore.save(new ProductRemovedFromCartEvent(command.cartId, command.productId));
    }
}