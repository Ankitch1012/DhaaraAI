package com.dhaaraai.service;

import com.dhaaraai.dto.LawyerResponse;
import com.dhaaraai.entity.Lawyer;
import com.dhaaraai.repository.LawyerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LawyerService {
    
    private final LawyerRepository lawyerRepository;
    
    public LawyerService(LawyerRepository lawyerRepository) {
        this.lawyerRepository = lawyerRepository;
    }
    
    @Transactional(readOnly = true)
    public List<LawyerResponse> searchLawyers(String specialization) {
        List<Lawyer> lawyers;
        
        if (specialization != null && !specialization.isEmpty()) {
            lawyers = lawyerRepository.findBySpecialization(specialization);
        } else {
            lawyers = lawyerRepository.findAll();
        }
        
        return lawyers.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public LawyerResponse getLawyerById(Long id) {
        Lawyer lawyer = lawyerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Lawyer not found"));
        return mapToResponse(lawyer);
    }
    
    private LawyerResponse mapToResponse(Lawyer lawyer) {
        LawyerResponse response = new LawyerResponse();
        response.setId(lawyer.getId());
        response.setUserId(lawyer.getUser().getId());
        response.setFullName(lawyer.getUser().getFullName());
        response.setEmail(lawyer.getUser().getEmail());
        response.setPhone(lawyer.getUser().getPhone());
        response.setBarCouncilNumber(lawyer.getBarCouncilNumber());
        response.setBio(lawyer.getBio());
        response.setSpecializations(lawyer.getSpecializations());
        response.setExperienceYears(lawyer.getExperienceYears());
        response.setRatingAvg(lawyer.getRatingAvg());
        response.setTotalReviews(lawyer.getTotalReviews());
        response.setIsVerified(lawyer.getIsVerified());
        response.setCity(lawyer.getCity());
        response.setState(lawyer.getState());
        return response;
    }
}

