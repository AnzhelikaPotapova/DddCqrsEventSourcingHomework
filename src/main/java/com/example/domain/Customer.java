package com.example.domain;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String id;
    private final User user;
    private final List<String> orderIds = new ArrayList<>();

    public Customer(String id, User user) {
        this.id = id;
        this.user = user;
    }

    public void addOrder(String orderId) {
        orderIds.add(orderId);
    }

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public List<String> getOrderIds() {
        return orderIds;
    }
}