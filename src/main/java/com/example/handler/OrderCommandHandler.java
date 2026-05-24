package com.example.handler;

import com.example.command.CreateOrderCommand;
import com.example.domain.Cart;
import com.example.event.CartCreatedEvent;
import com.example.event.DomainEvent;
import com.example.event.OrderCreatedEvent;
import com.example.event.ProductAddedToCartEvent;
import com.example.event.ProductRemovedFromCartEvent;
import com.example.store.EventStore;

public class OrderCommandHandler {
    private final EventStore eventStore;

    public OrderCommandHandler(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void handle(CreateOrderCommand command) {
        Cart cart = restoreCart(command.cartId);

        if (cart.getProducts().isEmpty()) {
            throw new IllegalArgumentException("Нельзя создать заказ из пустой корзины");
        }

        eventStore.save(new OrderCreatedEvent(
                command.orderId,
                command.customerId,
                cart.getProducts()
        ));
    }

    private Cart restoreCart(String cartId) {
        Cart cart = new Cart();

        for (DomainEvent event : eventStore.getEvents(cartId)) {
            if (event instanceof CartCreatedEvent) {
                cart.apply((CartCreatedEvent) event);
            } else if (event instanceof ProductAddedToCartEvent) {
                cart.apply((ProductAddedToCartEvent) event);
            } else if (event instanceof ProductRemovedFromCartEvent) {
                cart.apply((ProductRemovedFromCartEvent) event);
            }
        }

        return cart;
    }
}