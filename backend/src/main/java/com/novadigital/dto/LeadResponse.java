package com.novadigital.dto;

import com.novadigital.entity.ContactLead;
import com.novadigital.entity.LeadStatus;
import java.time.Instant;

public record LeadResponse(Long id, String name, String email, String company, String subject, String message, LeadStatus status, Instant createdAt, Instant updatedAt) {
 public static LeadResponse from(ContactLead l){return new LeadResponse(l.getId(),l.getName(),l.getEmail(),l.getCompany(),l.getSubject(),l.getMessage(),l.getStatus(),l.getCreatedAt(),l.getUpdatedAt());}
}
