package com.novadigital.dto;

public record LoginResponse(String token, String email, long expiresIn) {}
