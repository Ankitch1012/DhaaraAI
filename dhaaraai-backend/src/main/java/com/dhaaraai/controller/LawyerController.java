package com.dhaaraai.controller;

import com.dhaaraai.dto.LawyerResponse;
import com.dhaaraai.service.LawyerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lawyers")
public class LawyerController {
    
    private final LawyerService lawyerService;
    
    public LawyerController(LawyerService lawyerService) {
        this.lawyerService = lawyerService;
    }
    
    @GetMapping
    public ResponseEntity<List<LawyerResponse>> searchLawyers(
        @RequestParam(required = false) String specialization
    ) {
        List<LawyerResponse> lawyers = lawyerService.searchLawyers(specialization);
        return ResponseEntity.ok(lawyers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<LawyerResponse> getLawyerById(@PathVariable Long id) {
        LawyerResponse lawyer = lawyerService.getLawyerById(id);
        return ResponseEntity.ok(lawyer);
    }
}

