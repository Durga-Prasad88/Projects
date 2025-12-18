package com.example.zoho.controller;

import com.example.zoho.dto.LeadDto;
import com.example.zoho.service.ZohoCrmService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/zoho")
@RequiredArgsConstructor
public class ZohoCrmController {

    private final ZohoCrmService zohoCrmService;

    /**
     * Simple health endpoint
     */
    @GetMapping("/ping")
    public String ping() {
        return "Zoho CRM integration is up!";
    }

    /**
     * GET Leads from Zoho CRM
     */
    @GetMapping("/leads")
    public Mono<ResponseEntity<Map>> getLeads() {
        return zohoCrmService.getLeads()
                .map(ResponseEntity::ok);
    }

    /**
     * Create a new lead
     */
    @PostMapping("/leads")
    public Mono<ResponseEntity<Map>> createLead(@RequestBody LeadDto leadDto) {
        return zohoCrmService.createLead(leadDto)
                .map(ResponseEntity::ok);
    }
}
