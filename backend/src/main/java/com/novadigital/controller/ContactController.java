package com.novadigital.controller;

import com.novadigital.dto.*;
import com.novadigital.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/contact")
public class ContactController {
 private final LeadService leads;
 public ContactController(LeadService leads){this.leads=leads;}
 @PostMapping public ResponseEntity<LeadResponse> create(@Valid @RequestBody ContactRequest request){return ResponseEntity.status(HttpStatus.CREATED).body(leads.create(request));}
}
