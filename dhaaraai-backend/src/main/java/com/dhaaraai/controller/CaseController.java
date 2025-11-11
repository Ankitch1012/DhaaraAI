package com.dhaaraai.controller;

import com.dhaaraai.dto.AssignLawyerRequest;
import com.dhaaraai.dto.CaseRequest;
import com.dhaaraai.dto.CaseResponse;
import com.dhaaraai.service.CaseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
public class CaseController {
    
    private final CaseService caseService;
    
    public CaseController(CaseService caseService) {
        this.caseService = caseService;
    }
    
    @PostMapping
    public ResponseEntity<CaseResponse> createCase(@Valid @RequestBody CaseRequest request) {
        CaseResponse response = caseService.createCase(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/my")
    public ResponseEntity<List<CaseResponse>> getMyCases() {
        List<CaseResponse> cases = caseService.getMyCases();
        return ResponseEntity.ok(cases);
    }
    
    @GetMapping("/open")
    public ResponseEntity<List<CaseResponse>> getOpenCases() {
        List<CaseResponse> cases = caseService.getOpenCases();
        return ResponseEntity.ok(cases);
    }
    
    @PutMapping("/{caseId}/assign-lawyer")
    public ResponseEntity<CaseResponse> assignLawyer(
            @PathVariable Long caseId,
            @Valid @RequestBody AssignLawyerRequest request) {
        CaseResponse response = caseService.assignLawyerToCase(caseId, request.getLawyerId());
        return ResponseEntity.ok(response);
    }
}

