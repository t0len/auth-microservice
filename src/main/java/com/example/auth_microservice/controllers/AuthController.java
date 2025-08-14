package com.example.auth_microservice.controllers;

import com.example.auth_microservice.dto.AuthenticationRequest;
import com.example.auth_microservice.dto.RegisterRequest;
import com.example.auth_microservice.entity.User;
import com.example.auth_microservice.service.AuthorizationService;
import com.example.auth_microservice.service.JwtService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")

public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final AuthorizationService authorizationService;
    private final UserDetailsService userDetailsService;

    public AuthController(AuthenticationManager authManager, JwtService jwtService, AuthorizationService authorizationService, UserDetailsService userDetailsService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.authorizationService = authorizationService;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request){
        User user = authorizationService.register(
                request.getUsername(),
                request.getLastname(),
                request.getEmail(),
                request.getPassword()
        );
        UserDetails uds = userDetailsService.loadUserByUsername(user.getEmail());

        String token = jwtService.generateToken(uds);

        AuthResponse authResponse = new AuthResponse(
                user.getUsername(),
                user.getLastname(),
                token
        );

        return ResponseEntity.ok(authResponse);
    }
    @PostMapping("/authenticate")
    public ResponseEntity<AuthResponse> register(@Valid@RequestBody AuthenticationRequest request){
        try {
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );
        } catch (BadCredentialsException ex){
            return ResponseEntity
                    .status(401)
                    .body(new AuthResponse(null, null, "Invalid credentials"));
        }
        UserDetails uds = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(uds);
        User user = (User) uds;

        AuthResponse resp = new AuthResponse(
                user.getUsername(),
                user.getLastname(),
                token
        );
        return ResponseEntity.ok(resp);
    }
}
