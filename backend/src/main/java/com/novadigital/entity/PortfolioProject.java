package com.novadigital.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="portfolio_projects")
public class PortfolioProject {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=120) private String slug;
 @Column(nullable=false,length=160) private String title;
 @Column(nullable=false,length=2400) private String description;
 @Column(length=500) private String imageUrl;
 @Column(length=1000) private String technologyTags;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="service_id") private AgencyService service;
 @Column(nullable=false) private boolean featured;
 @Column(nullable=false,updatable=false) private Instant createdAt;
 @Column(nullable=false) private Instant updatedAt;
 @PrePersist void create(){createdAt=updatedAt=Instant.now();}
 @PreUpdate void update(){updatedAt=Instant.now();}
 public Long getId(){return id;} public String getSlug(){return slug;} public String getTitle(){return title;} public String getDescription(){return description;} public String getImageUrl(){return imageUrl;} public String getTechnologyTags(){return technologyTags;} public AgencyService getService(){return service;} public boolean isFeatured(){return featured;}
}
