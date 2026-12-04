package com.novadigital.service;

import com.novadigital.dto.*;
import com.novadigital.entity.*;
import com.novadigital.repository.ContactLeadRepository;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;

@Service
public class LeadService {
 private final ContactLeadRepository leads;
 public LeadService(ContactLeadRepository leads){this.leads=leads;}
 @Transactional public LeadResponse create(ContactRequest r){ContactLead l=new ContactLead();l.setName(r.name().trim());l.setEmail(r.email().trim().toLowerCase(Locale.ROOT));l.setCompany(blankToNull(r.company()));l.setSubject(r.subject().trim());l.setMessage(r.message().trim());return LeadResponse.from(leads.save(l));}
 @Transactional(readOnly=true) public Page<LeadResponse> list(int page,int size,LeadStatus status,String search){if(page<0||size<1||size>100)throw new IllegalArgumentException("Page must be non-negative and size must be between 1 and 100");Specification<ContactLead> spec=(root,q,cb)->cb.conjunction();if(status!=null)spec=spec.and((root,q,cb)->cb.equal(root.get("status"),status));if(search!=null&&!search.isBlank()){String term="%"+search.trim().toLowerCase(Locale.ROOT)+"%";spec=spec.and((root,q,cb)->cb.or(cb.like(cb.lower(root.get("name")),term),cb.like(cb.lower(root.get("email")),term),cb.like(cb.lower(root.get("company")),term),cb.like(cb.lower(root.get("subject")),term)));}return leads.findAll(spec,PageRequest.of(page,size,Sort.by(Sort.Direction.DESC,"createdAt"))).map(LeadResponse::from);}
 @Transactional(readOnly=true) public LeadResponse get(long id){return LeadResponse.from(leads.findById(id).orElseThrow(()->new java.util.NoSuchElementException("Lead not found")));}
 @Transactional public LeadResponse status(long id,LeadStatus status){ContactLead l=leads.findById(id).orElseThrow(()->new java.util.NoSuchElementException("Lead not found"));l.setStatus(status);return LeadResponse.from(l);}
 public void delete(long id){if(!leads.existsById(id))throw new java.util.NoSuchElementException("Lead not found");leads.deleteById(id);}
 public long total(){return leads.count();} public long count(LeadStatus s){return leads.countByStatus(s);}
 private String blankToNull(String v){return v==null||v.isBlank()?null:v.trim();}
}
