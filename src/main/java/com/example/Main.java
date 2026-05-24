package com.example;

import com.example.command.AddProductToCartCommand;
import com.example.command.CreateCartCommand;
import com.example.command.CreateOrderCommand;
import com.example.command.CreateProductCommand;
import com.example.command.RemoveProductFromCartCommand;
import com.example.domain.Customer;
import com.example.domain.User;
import com.example.event.DomainEvent;
import com.example.handler.CartCommandHandler;
import com.example.handler.OrderCommandHandler;
import com.example.handler.ProductCommandHandler;
import com.example.projection.CartProjection;
import com.example.projection.OrderProjection;
import com.example.projection.ProductProjection;
import com.example.store.EventStore;

public class Main {

    public static void main(String[] args) {
        EventStore eventStore = new EventStore();

        ProductCommandHandler productHandler = new ProductCommandHandler(eventStore);
        CartCommandHandler cartHandler = new CartCommandHandler(eventStore);
        OrderCommandHandler orderHandler = new OrderCommandHandler(eventStore);

        User user = new User("u-1", "anzhelika", "CUSTOMER");
        Customer customer = new Customer("c-1", user);

        productHandler.handle(new CreateProductCommand("p-1", "Ноутбук", 85000));
        productHandler.handle(new CreateProductCommand("p-2", "Мышь", 3500));

        cartHandler.handle(new CreateCartCommand("cart-1", customer.getId()));
        cartHandler.handle(new AddProductToCartCommand("cart-1", customer.getId(), "p-1", 1));
        cartHandler.handle(new AddProductToCartCommand("cart-1", customer.getId(), "p-2", 2));
        cartHandler.handle(new RemoveProductFromCartCommand("cart-1", "p-2"));

        orderHandler.handle(new CreateOrderCommand("order-1", customer.getId(), "cart-1"));
        customer.addOrder("order-1");

        ProductProjection productProjection = new ProductProjection();
        CartProjection cartProjection = new CartProjection();
        OrderProjection orderProjection = new OrderProjection();

        for (DomainEvent event : eventStore.getAllEvents()) {
            productProjection.apply(event);
            cartProjection.apply(event);
            orderProjection.apply(event);
        }

        System.out.println();
        productProjection.printProducts();

        System.out.println();
        cartProjection.printCart("cart-1");

        System.out.println();
        orderProjection.printOrders();

        System.out.println();
        System.out.println("Пользователь: " + user.getLogin());
        System.out.println("Клиент: " + customer.getId());
        System.out.println("История заказов клиента: " + customer.getOrderIds());
    }
}