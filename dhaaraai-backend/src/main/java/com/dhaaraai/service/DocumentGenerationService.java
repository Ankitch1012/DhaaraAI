package com.dhaaraai.service;

import com.dhaaraai.config.AIServiceConfig;
import com.dhaaraai.dto.DocumentGenerationRequest;
import com.dhaaraai.dto.DocumentResponse;
import com.dhaaraai.entity.Case;
import com.dhaaraai.entity.Document;
import com.dhaaraai.entity.User;
import com.dhaaraai.repository.CaseRepository;
import com.dhaaraai.repository.DocumentRepository;
import com.dhaaraai.repository.UserRepository;
import com.dhaaraai.security.UserDetailsImpl;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * DocumentGenerationService - AI-Powered Document Generation
 * 
 * Generates legal documents dynamically with AI assistance
 * Supports PDF and DOCX formats
 */
@Service
public class DocumentGenerationService {
    
    private static final Logger logger = LoggerFactory.getLogger(DocumentGenerationService.class);
    
    private final DocumentRepository documentRepository;
    private final CaseRepository caseRepository;
    private final UserRepository userRepository;
    private final AIServiceConfig config;
    
    public DocumentGenerationService(DocumentRepository documentRepository,
                                    CaseRepository caseRepository,
                                    UserRepository userRepository,
                                    AIServiceConfig config) {
        this.documentRepository = documentRepository;
        this.caseRepository = caseRepository;
        this.userRepository = userRepository;
        this.config = config;
    }
    
    @Transactional
    public DocumentResponse generateDocument(DocumentGenerationRequest request) throws IOException {
        logger.info("📄 Generating document: type={}, caseId={}", 
                   request.getDocumentType(), request.getCaseId());
        
        // Get current user
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        User user = userRepository.findById(userDetails.getId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Get case if provided
        Case caseEntity = null;
        if (request.getCaseId() != null) {
            caseEntity = caseRepository.findById(request.getCaseId())
                .orElseThrow(() -> new RuntimeException("Case not found"));
        }
        
        // Generate the document file
        String fileName = generateFileName(request.getDocumentType());
        Path filePath = generateDocumentFile(request, user, fileName);
        
        // Save document metadata
        Document document = new Document();
        document.setUser(user);
        document.setCaseEntity(caseEntity);
        document.setDocumentType(request.getDocumentType());
        document.setFileName(fileName);
        document.setFilePath(filePath.toString());
        document.setFileUrl(config.getDocumentsBaseUrl() + "/" + document.getId());
        document.setGeneratedByAi(true);
        document.setAiPrompt(buildAIPrompt(request));
        document.setStatus(Document.DocumentStatus.GENERATED);
        
        document = documentRepository.save(document);
        
        // Update file URL with actual ID
        document.setFileUrl(config.getDocumentsBaseUrl() + "/" + document.getId());
        document = documentRepository.save(document);
        
        logger.info("✅ Document generated successfully: {}", fileName);
        
        return convertToResponse(document);
    }
    
    private Path generateDocumentFile(DocumentGenerationRequest request, User user, String fileName) 
            throws IOException {
        
        // Ensure storage directory exists
        Path storagePath = Paths.get(config.getDocumentsStoragePath());
        Files.createDirectories(storagePath);
        
        Path filePath = storagePath.resolve(fileName);
        
        switch (request.getDocumentType().toUpperCase()) {
            case "NDA":
                generateNDA(filePath, user, request.getUserDetails());
                break;
            case "RENTAL_AGREEMENT":
            case "RENTALAGREEMENT":
                generateRentalAgreement(filePath, user, request.getUserDetails());
                break;
            case "POWER_OF_ATTORNEY":
            case "POWEROFATTORNEY":
                generatePowerOfAttorney(filePath, user, request.getUserDetails());
                break;
            default:
                generateGenericDocument(filePath, user, request);
        }
        
        return filePath;
    }
    
    /**
     * Generate NDA (Non-Disclosure Agreement) PDF
     */
    private void generateNDA(Path filePath, User user, Map<String, Object> details) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
                contentStream.newLineAtOffset(50, 750);
                contentStream.showText("NON-DISCLOSURE AGREEMENT");
                
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("This Agreement is entered into on: " + 
                                     LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("Between:");
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("Party A: " + user.getFullName());
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("Email: " + user.getEmail());
                
                if (details != null && details.containsKey("partyBName")) {
                    contentStream.newLineAtOffset(0, -25);
                    contentStream.showText("Party B: " + details.get("partyBName"));
                }
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("1. CONFIDENTIALITY");
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("   The receiving party agrees to keep all confidential information disclosed");
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("   by the disclosing party in strict confidence.");
                
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("2. NON-DISCLOSURE");
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("   The receiving party shall not disclose confidential information to any");
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("   third party without prior written consent.");
                
                contentStream.newLineAtOffset(0, -50);
                contentStream.setFont(PDType1Font.HELVETICA_BOLD_OBLIQUE, 10);
                contentStream.showText("*** AI-Generated Document - Review by legal counsel recommended ***");
                
                contentStream.endText();
            }
            
            document.save(filePath.toFile());
        }
        
        logger.info("✅ NDA generated at: {}", filePath);
    }
    
    /**
     * Generate Rental Agreement PDF
     */
    private void generateRentalAgreement(Path filePath, User user, Map<String, Object> details) 
            throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
                contentStream.newLineAtOffset(50, 750);
                contentStream.showText("RENTAL AGREEMENT");
                
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("Landlord: " + user.getFullName());
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("Contact: " + user.getPhone());
                
                if (details != null) {
                    if (details.containsKey("tenantName")) {
                        contentStream.newLineAtOffset(0, -25);
                        contentStream.showText("Tenant: " + details.get("tenantName"));
                    }
                    if (details.containsKey("propertyAddress")) {
                        contentStream.newLineAtOffset(0, -25);
                        contentStream.showText("Property Address: " + details.get("propertyAddress"));
                    }
                    if (details.containsKey("monthlyRent")) {
                        contentStream.newLineAtOffset(0, -25);
                        contentStream.showText("Monthly Rent: ₹" + details.get("monthlyRent"));
                    }
                }
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("TERMS AND CONDITIONS:");
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("1. The tenant agrees to pay rent by the 5th of each month.");
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("2. The tenant shall maintain the property in good condition.");
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("3. This agreement is valid for a period of 11 months.");
                
                contentStream.newLineAtOffset(0, -50);
                contentStream.setFont(PDType1Font.HELVETICA_BOLD_OBLIQUE, 10);
                contentStream.showText("*** AI-Generated Document - Review by legal counsel recommended ***");
                
                contentStream.endText();
            }
            
            document.save(filePath.toFile());
        }
        
        logger.info("✅ Rental Agreement generated at: {}", filePath);
    }
    
    /**
     * Generate Power of Attorney PDF
     */
    private void generatePowerOfAttorney(Path filePath, User user, Map<String, Object> details) 
            throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
                contentStream.newLineAtOffset(50, 750);
                contentStream.showText("POWER OF ATTORNEY");
                
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("This Power of Attorney is executed on: " + 
                                     LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("Principal: " + user.getFullName());
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("Address: " + (details != null && details.containsKey("address") ? 
                                     details.get("address") : "_______________"));
                
                if (details != null && details.containsKey("attorneyName")) {
                    contentStream.newLineAtOffset(0, -25);
                    contentStream.showText("Attorney-in-Fact: " + details.get("attorneyName"));
                }
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("The Principal hereby appoints the Attorney-in-Fact to:");
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("- Act on behalf of the Principal in legal matters");
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("- Sign documents on behalf of the Principal");
                contentStream.newLineAtOffset(0, -15);
                contentStream.showText("- Make decisions as specified in this document");
                
                contentStream.newLineAtOffset(0, -50);
                contentStream.setFont(PDType1Font.HELVETICA_BOLD_OBLIQUE, 10);
                contentStream.showText("*** AI-Generated Document - Review by legal counsel recommended ***");
                
                contentStream.endText();
            }
            
            document.save(filePath.toFile());
        }
        
        logger.info("✅ Power of Attorney generated at: {}", filePath);
    }
    
    /**
     * Generate generic document for unknown types
     */
    private void generateGenericDocument(Path filePath, User user, DocumentGenerationRequest request) 
            throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
                contentStream.newLineAtOffset(50, 750);
                contentStream.showText(request.getDocumentType().toUpperCase().replace("_", " "));
                
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(0, -30);
                contentStream.showText("Generated on: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
                
                contentStream.newLineAtOffset(0, -40);
                contentStream.showText("Created for: " + user.getFullName());
                
                contentStream.newLineAtOffset(0, -50);
                contentStream.setFont(PDType1Font.HELVETICA_BOLD_OBLIQUE, 10);
                contentStream.showText("*** AI-Generated Document - Template pending ***");
                
                contentStream.endText();
            }
            
            document.save(filePath.toFile());
        }
    }
    
    private String generateFileName(String documentType) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        return documentType.toLowerCase().replace(" ", "_") + "_" + timestamp + ".pdf";
    }
    
    private String buildAIPrompt(DocumentGenerationRequest request) {
        // TODO: Phase 2 - Use this for actual AI generation
        return "Generate " + request.getDocumentType() + " document with details: " + request.getUserDetails();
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

