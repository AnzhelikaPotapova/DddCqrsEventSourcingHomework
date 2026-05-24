package com.example.handler;

import com.example.command.CreateProductCommand;
import com.example.event.ProductCreatedEvent;
import com.example.store.EventStore;

public class ProductCommandHandler {
    private final EventStore eventStore;

    public ProductCommandHandler(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void handle(CreateProductCommand command) {
        if (command.price <= 0) {
            throw new IllegalArgumentException("Цена товара должна быть больше нуля");
        }

        eventStore.save(new ProductCreatedEvent(
                command.productId,
                command.name,
                command.price
        ));
    }
}