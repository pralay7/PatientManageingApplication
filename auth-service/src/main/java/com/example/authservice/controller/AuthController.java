package com.example.authservice.controller;


import com.example.authservice.dto.AuthRequestDto;
import com.example.authservice.dto.AuthResponseDto;
import com.example.authservice.services.AuthService;
import com.example.authservice.util.JwtUtil;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody AuthRequestDto authRequestDto, HttpEntity<Object> httpEntity) {

        Optional<String> OptionalToken = authService.authenticate(authRequestDto);
        if (OptionalToken.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = OptionalToken.get();

        return ResponseEntity.ok(new AuthResponseDto(token));

    }
    @GetMapping("/validate")
    public ResponseEntity<Void> auth(@RequestHeader("Authorization") String token) {
        // standard
        //Authorization: Bearer <token>
        if (token == null || !token.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return authService.validateToken(token.substring(7))?
                ResponseEntity.ok().build()
                :ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

    }
}
