package com.dhaaraai.repository;

import com.dhaaraai.entity.VapiSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VapiSessionRepository extends JpaRepository<VapiSession, Long> {
    
    Optional<VapiSession> findBySessionId(String sessionId);
    
    List<VapiSession> findByUserId(Long userId);
}

