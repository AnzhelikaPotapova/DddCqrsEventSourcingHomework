package com.example.command;

public class RemoveProductFromCartCommand {
    public final String cartId;
    public final String productId;

    public RemoveProductFromCartCommand(String cartId, String productId) {
        this.cartId = cartId;
        this.productId = productId;
    }
}