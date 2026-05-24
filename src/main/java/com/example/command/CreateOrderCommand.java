package com.example.command;

public class CreateOrderCommand {
    public final String orderId;
    public final String customerId;
    public final String cartId;

    public CreateOrderCommand(String orderId, String customerId, String cartId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.cartId = cartId;
    }
}