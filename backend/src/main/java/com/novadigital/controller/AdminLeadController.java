package com.novadigital.controller;

import com.novadigital.dto.*;
import com.novadigital.entity.LeadStatus;
import com.novadigital.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/admin/leads")
public class AdminLeadController {
 private final LeadService leads;
 public AdminLeadController(LeadService leads){this.leads=leads;}
 @GetMapping public Page<LeadResponse> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(required=false) LeadStatus status,@RequestParam(required=false) String search){return leads.list(page,size,status,search);}
 @GetMapping("/{id}") public LeadResponse get(@PathVariable long id){return leads.get(id);}
 @PatchMapping("/{id}/status") public LeadResponse update(@PathVariable long id,@Valid @RequestBody StatusRequest request){return leads.status(id,request.status());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable long id){leads.delete(id);return ResponseEntity.noContent().build();}
}
