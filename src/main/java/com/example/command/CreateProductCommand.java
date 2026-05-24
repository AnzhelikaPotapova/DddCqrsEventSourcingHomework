package com.example.command;

public class CreateProductCommand {
    public final String productId;
    public final String name;
    public final double price;

    public CreateProductCommand(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }
}