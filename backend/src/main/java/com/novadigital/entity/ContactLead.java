package com.novadigital.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "contact_leads", indexes = @Index(name = "idx_lead_created_at", columnList = "created_at"))
public class ContactLead {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 120) private String name;
    @Column(nullable = false, length = 254) private String email;
    @Column(length = 160) private String company;
    @Column(nullable = false, length = 180) private String subject;
    @Column(nullable = false, length = 4000) private String message;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) private LeadStatus status = LeadStatus.NEW;
    @Column(name = "created_at", nullable = false, updatable = false) private Instant createdAt;
    @Column(name = "updated_at", nullable = false) private Instant updatedAt;
    @PrePersist void created() { createdAt = updatedAt = Instant.now(); }
    @PreUpdate void updated() { updatedAt = Instant.now(); }
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getCompany(){return company;} public void setCompany(String v){company=v;}
    public String getSubject(){return subject;} public void setSubject(String v){subject=v;} public String getMessage(){return message;} public void setMessage(String v){message=v;}
    public LeadStatus getStatus(){return status;} public void setStatus(LeadStatus v){status=v;} public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}
