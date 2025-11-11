package com.dhaaraai.repository;

import com.dhaaraai.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    List<Payment> findByCitizenId(Long citizenId);
    
    List<Payment> findByLawyerId(Long lawyerId);
    
    List<Payment> findByStatus(Payment.PaymentStatus status);
}

