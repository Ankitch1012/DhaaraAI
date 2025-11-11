package com.dhaaraai.repository;

import com.dhaaraai.entity.LawyerMatchScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LawyerMatchScoreRepository extends JpaRepository<LawyerMatchScore, Long> {
    
    List<LawyerMatchScore> findByCaseEntityId(Long caseId);
    
    @Query("SELECT m FROM LawyerMatchScore m WHERE m.caseEntity.id = :caseId ORDER BY m.matchScore DESC")
    List<LawyerMatchScore> findTopMatchesByCaseId(@Param("caseId") Long caseId);
}

