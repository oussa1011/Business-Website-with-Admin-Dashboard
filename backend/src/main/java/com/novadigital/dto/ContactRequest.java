package com.novadigital.dto;

import jakarta.validation.constraints.*;

public record ContactRequest(@NotBlank @Size(max=120) String name, @NotBlank @Email @Size(max=254) String email,
 @Size(max=160) String company, @NotBlank @Size(max=180) String subject, @NotBlank @Size(min=10,max=4000) String message) {}
