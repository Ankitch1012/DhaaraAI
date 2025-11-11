package com.dhaaraai.service;

import com.dhaaraai.dto.CaseRequest;
import com.dhaaraai.dto.CaseResponse;
import com.dhaaraai.entity.Case;
import com.dhaaraai.entity.Lawyer;
import com.dhaaraai.entity.User;
import com.dhaaraai.repository.CaseRepository;
import com.dhaaraai.repository.LawyerRepository;
import com.dhaaraai.repository.UserRepository;
import com.dhaaraai.security.UserDetailsImpl;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CaseService {
    
    private final CaseRepository caseRepository;
    private final UserRepository userRepository;
    private final LawyerRepository lawyerRepository;
    
    public CaseService(CaseRepository caseRepository, UserRepository userRepository, LawyerRepository lawyerRepository) {
        this.caseRepository = caseRepository;
        this.userRepository = userRepository;
        this.lawyerRepository = lawyerRepository;
    }
    
    @Transactional
    public CaseResponse createCase(CaseRequest request) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        
        User citizen = userRepository.findById(userDetails.getId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Case caseEntity = new Case();
        caseEntity.setCitizen(citizen);
        caseEntity.setTitle(request.getTitle());
        caseEntity.setDescription(request.getDescription());
        caseEntity.setCategory(request.getCategory());
        caseEntity.setPriority(request.getPriority());
        caseEntity.setLocation(request.getLocation());
        caseEntity.setStatus(Case.CaseStatus.OPEN);
        
        caseEntity = caseRepository.save(caseEntity);
        
        return mapToResponse(caseEntity);
    }
    
    @Transactional(readOnly = true)
    public List<CaseResponse> getMyCases() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        
        User user = userRepository.findById(userDetails.getId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Case> cases;
        
        if (user.getRole() == User.UserRole.CITIZEN) {
            cases = caseRepository.findByCitizenId(user.getId());
        } else if (user.getRole() == User.UserRole.LAWYER) {
            Lawyer lawyer = lawyerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Lawyer profile not found"));
            cases = caseRepository.findByLawyerId(lawyer.getId());
        } else {
            cases = caseRepository.findAll();
        }
        
        return cases.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<CaseResponse> getOpenCases() {
        return caseRepository.findByStatus(Case.CaseStatus.OPEN).stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public CaseResponse assignLawyerToCase(Long caseId, Long lawyerId) {
        // Get the current user
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        
        User user = userRepository.findById(userDetails.getId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Find the case
        Case caseEntity = caseRepository.findById(caseId)
            .orElseThrow(() -> new RuntimeException("Case not found"));
        
        // Verify the user owns this case
        if (!caseEntity.getCitizen().getId().equals(user.getId())) {
            throw new RuntimeException("You can only assign lawyers to your own cases");
        }
        
        // Find the lawyer
        Lawyer lawyer = lawyerRepository.findById(lawyerId)
            .orElseThrow(() -> new RuntimeException("Lawyer not found"));
        
        // Assign the lawyer and update status
        caseEntity.setLawyer(lawyer);
        caseEntity.setStatus(Case.CaseStatus.ASSIGNED);
        
        caseEntity = caseRepository.save(caseEntity);
        
        return mapToResponse(caseEntity);
    }
    
    private CaseResponse mapToResponse(Case caseEntity) {
        CaseResponse response = new CaseResponse();
        response.setId(caseEntity.getId());
        response.setTitle(caseEntity.getTitle());
        response.setDescription(caseEntity.getDescription());
        response.setCategory(caseEntity.getCategory());
        response.setStatus(caseEntity.getStatus());
        response.setPriority(caseEntity.getPriority());
        response.setLocation(caseEntity.getLocation());
        response.setCitizenId(caseEntity.getCitizen().getId());
        response.setCitizenName(caseEntity.getCitizen().getFullName());
        
        if (caseEntity.getLawyer() != null) {
            response.setLawyerId(caseEntity.getLawyer().getId());
            response.setLawyerName(caseEntity.getLawyer().getUser().getFullName());
        }
        
        response.setCreatedAt(caseEntity.getCreatedAt());
        response.setUpdatedAt(caseEntity.getUpdatedAt());
        
        return response;
    }
}

