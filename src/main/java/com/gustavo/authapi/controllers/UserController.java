package com.gustavo.authapi.controllers;

import com.gustavo.authapi.domain.user.UserRepository;
import com.gustavo.authapi.dto.MessageResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public ResponseEntity<?> getUser(){
        return ResponseEntity.ok(new MessageResponseDTO("OK"));
    }

}
