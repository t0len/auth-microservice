package com.example.auth_microservice.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/hello")
    public ResponseEntity<String> hello(Authentication auth) {

        String user = auth.getName();
        return ResponseEntity.ok("Hello, " + user + "!");
    }
}