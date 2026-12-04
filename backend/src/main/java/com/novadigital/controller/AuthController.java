package com.novadigital.controller;

import com.novadigital.dto.*;
import com.novadigital.repository.AdminUserRepository;
import com.novadigital.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AdminUserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthController(AdminUserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request){var user=users.findByEmailIgnoreCase(request.email());if(user.isEmpty()||!encoder.matches(request.password(),user.get().getPasswordHash()))return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(java.util.Map.of("error","Invalid email or password"));return ResponseEntity.ok(new LoginResponse(jwt.create(user.get().getEmail()),user.get().getEmail(),jwt.expiration()/1000));}
}
