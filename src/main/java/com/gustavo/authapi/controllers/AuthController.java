package com.gustavo.authapi.controllers;

import com.gustavo.authapi.domain.user.User;
import com.gustavo.authapi.domain.user.UserRepository;
import com.gustavo.authapi.dto.LoginRequestDTO;
import com.gustavo.authapi.dto.RegisterRequestDTO;
import com.gustavo.authapi.dto.AuthResponseDTO;
import com.gustavo.authapi.infra.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO requestBody){
        User user = this.repository.findByEmail(requestBody.email()).orElseThrow(() -> new RuntimeException("User not found"));
        if(passwordEncoder.matches(requestBody.password(), user.getPassword())){
            String token = this.tokenService.generateToken(user);
            return ResponseEntity.ok(new AuthResponseDTO(token, user.getName()));
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDTO requestBody){

        Optional<User> user = this.repository.findByEmail(requestBody.email());

        if (user.isEmpty()){
            User newUser = new User();
            newUser.setPassword(passwordEncoder.encode(requestBody.password()));
            newUser.setName(requestBody.name());
            newUser.setEmail(requestBody.email());
            this.repository.save(newUser);

            String token = this.tokenService.generateToken(newUser);
            return ResponseEntity.ok(new AuthResponseDTO(token, newUser.getName()));
        }

        return ResponseEntity.badRequest().build();

    }
}
