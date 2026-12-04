package com.novadigital.controller;

import com.novadigital.entity.LeadStatus;
import com.novadigital.service.LeadService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/admin/dashboard")
public class AdminDashboardController {
 private final LeadService leads;
 public AdminDashboardController(LeadService leads){this.leads=leads;}
 @GetMapping("/summary") public Map<String,Long> summary(){return Map.of("total",leads.total(),"new",leads.count(LeadStatus.NEW),"contacted",leads.count(LeadStatus.CONTACTED),"inProgress",leads.count(LeadStatus.IN_PROGRESS),"closed",leads.count(LeadStatus.CLOSED));}
}
