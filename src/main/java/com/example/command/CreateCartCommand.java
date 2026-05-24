package com.example.command;

public class CreateCartCommand {
    public final String cartId;
    public final String customerId;

    public CreateCartCommand(String cartId, String customerId) {
        this.cartId = cartId;
        this.customerId = customerId;
    }
}