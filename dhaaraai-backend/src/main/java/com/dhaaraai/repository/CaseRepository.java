package com.dhaaraai.repository;

import com.dhaaraai.entity.Case;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CaseRepository extends JpaRepository<Case, Long> {
    
    List<Case> findByCitizenId(Long citizenId);
    
    List<Case> findByLawyerId(Long lawyerId);
    
    List<Case> findByStatus(Case.CaseStatus status);
    
    List<Case> findByCategoryIgnoreCase(String category);
}

