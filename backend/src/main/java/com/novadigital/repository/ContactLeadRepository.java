package com.novadigital.repository;

import com.novadigital.entity.ContactLead;
import com.novadigital.entity.LeadStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface ContactLeadRepository extends JpaRepository<ContactLead, Long>, JpaSpecificationExecutor<ContactLead> {
    long countByStatus(LeadStatus status);
    @Query("select count(l) from ContactLead l") long countAllLeads();
}
