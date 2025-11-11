package com.dhaaraai.repository;

import com.dhaaraai.entity.Lawyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LawyerRepository extends JpaRepository<Lawyer, Long> {
    
    Optional<Lawyer> findByUserId(Long userId);
    
    @Query("SELECT l FROM Lawyer l WHERE :specialization MEMBER OF l.specializations")
    List<Lawyer> findBySpecialization(@Param("specialization") String specialization);
    
    List<Lawyer> findByIsVerifiedTrue();
    
    List<Lawyer> findByCityIgnoreCase(String city);
}

