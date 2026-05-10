package com.listes.bookme.auth.controller;


import com.listes.bookme.auth.dto.LoginRequest;
import com.listes.bookme.auth.dto.RegisterRequest;
import com.listes.bookme.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService userService;

    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        String token = userService.register(request.getUsername(),request.getEmail(),request.getPassword());
        return ResponseEntity.ok(token);
    }

    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        String token = userService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(token);
    }
}
