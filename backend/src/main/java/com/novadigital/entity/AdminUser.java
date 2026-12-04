package com.novadigital.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name = "admin_users")
public class AdminUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, unique=true, length=254) private String email;
    @Column(nullable=false) private String passwordHash;
    @Column(nullable=false, updatable=false) private Instant createdAt;
    protected AdminUser() {}
    public AdminUser(String email, String passwordHash){this.email=email;this.passwordHash=passwordHash;this.createdAt=Instant.now();}
    public Long getId(){return id;} public String getEmail(){return email;} public String getPasswordHash(){return passwordHash;}
}
