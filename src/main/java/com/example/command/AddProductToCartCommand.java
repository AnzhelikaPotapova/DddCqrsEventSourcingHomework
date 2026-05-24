package com.example.command;

public class AddProductToCartCommand {
    public final String cartId;
    public final String customerId;
    public final String productId;
    public final int quantity;

    public AddProductToCartCommand(String cartId, String customerId, String productId, int quantity) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.productId = productId;
        this.quantity = quantity;
    }
}