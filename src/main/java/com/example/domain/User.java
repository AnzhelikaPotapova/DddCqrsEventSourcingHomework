package com.example.domain;

public class User {
    private final String id;
    private final String login;
    private final String role;

    public User(String id, String login, String role) {
        this.id = id;
        this.login = login;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getRole() {
        return role;
    }
}