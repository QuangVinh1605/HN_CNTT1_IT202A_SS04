package org.example;

enum Action { DELETE_USER, LOCK_USER, VIEW_PROFILE }

public class User {
    private String username;
    private Role role;

    public User(String username, Role role) {
        this.username = username;
        this.role = role;
    }
    public Role getRole() { return role; }
}