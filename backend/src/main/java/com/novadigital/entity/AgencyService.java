package com.novadigital.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="services")
public class AgencyService {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=100) private String slug;
 @Column(nullable=false,length=140) private String name;
 @Column(nullable=false,length=2000) private String description;
 @Column(nullable=false) private boolean active=true;
 @Column(nullable=false,updatable=false) private Instant createdAt;
 @Column(nullable=false) private Instant updatedAt;
 @PrePersist void create(){createdAt=updatedAt=Instant.now();}
 @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getSlug(){return slug;} public String getName(){return name;} public String getDescription(){return description;} public boolean isActive(){return active;}
}
