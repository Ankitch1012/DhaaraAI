package com.dhaaraai.controller;

import com.dhaaraai.dto.DocumentGenerationRequest;
import com.dhaaraai.dto.DocumentResponse;
import com.dhaaraai.entity.Document;
import com.dhaaraai.repository.DocumentRepository;
import com.dhaaraai.security.UserDetailsImpl;
import com.dhaaraai.service.DocumentGenerationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "http://localhost:3000")
public class DocumentController {
    
    private static final Logger logger = LoggerFactory.getLogger(DocumentController.class);
    
    private final DocumentGenerationService documentGenerationService;
    private final DocumentRepository documentRepository;
    
    public DocumentController(DocumentGenerationService documentGenerationService,
                            DocumentRepository documentRepository) {
        this.documentGenerationService = documentGenerationService;
        this.documentRepository = documentRepository;
    }
    
    /**
     * Generate AI Document
     * POST /api/documents/generate
     */
    @PostMapping("/generate")
    public ResponseEntity<DocumentResponse> generateDocument(
            @Valid @RequestBody DocumentGenerationRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        
        logger.info("📄 Document generation request: type={}, userId={}", 
                   request.getDocumentType(), userDetails.getId());
        
        try {
            DocumentResponse response = documentGenerationService.generateDocument(request);
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            logger.error("❌ Error generating document: {}", e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }
    
    /**
     * Get user's documents
     * GET /api/documents/my
     */
    @GetMapping("/my")
    public ResponseEntity<List<DocumentResponse>> getMyDocuments(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        
        List<Document> documents = documentRepository.findByUserId(userDetails.getId());
        
        List<DocumentResponse> response = documents.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Download document
     * GET /api/documents/download/{id}
     */
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadDocument(@PathVariable Long id) {
        
        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Document not found"));
        
        File file = new File(document.getFilePath());
        
        if (!file.exists()) {
            logger.error("❌ Document file not found: {}", document.getFilePath());
            return ResponseEntity.notFound().build();
        }
        
        Resource resource = new FileSystemResource(file);
        
        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_PDF)
            .header(HttpHeaders.CONTENT_DISPOSITION, 
                   "attachment; filename=\"" + document.getFileName() + "\"")
            .body(resource);
    }
    
    private DocumentResponse convertToResponse(Document document) {
        DocumentResponse response = new DocumentResponse();
        response.setId(document.getId());
        response.setDocumentType(document.getDocumentType());
        response.setFileName(document.getFileName());
        response.setFileUrl(document.getFileUrl());
        response.setGeneratedByAi(document.getGeneratedByAi());
        response.setCreatedAt(document.getCreatedAt());
        return response;
    }
}

