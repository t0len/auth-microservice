package com.example.auth_microservice.controllers;

import lombok.AllArgsConstructor;
import lombok.Data;

public class AuthResponse {
    private String username;
    private String lastname;
    private String token;

    public AuthResponse(String username, String lastname, String token) {
        this.username = username;
        this.lastname = lastname;
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
