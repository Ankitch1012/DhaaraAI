package com.dhaaraai.service;

import com.dhaaraai.dto.AuthResponse;
import com.dhaaraai.dto.LoginRequest;
import com.dhaaraai.dto.RegisterRequest;
import com.dhaaraai.entity.Lawyer;
import com.dhaaraai.entity.User;
import com.dhaaraai.repository.LawyerRepository;
import com.dhaaraai.repository.UserRepository;
import com.dhaaraai.security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final LawyerRepository lawyerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    
    public AuthService(UserRepository userRepository, LawyerRepository lawyerRepository, 
                      PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.lawyerRepository = lawyerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }
    
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already taken!");
        }
        
        // Create user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        user.setIsActive(true);
        
        user = userRepository.save(user);
        
        // If lawyer, create lawyer profile
        if (request.getRole() == User.UserRole.LAWYER) {
            Lawyer lawyer = new Lawyer();
            lawyer.setUser(user);
            lawyer.setBarCouncilNumber(request.getBarCouncilNumber());
            lawyer.setBio(request.getBio());
            lawyer.setSpecializations(request.getSpecializations());
            lawyer.setExperienceYears(request.getExperienceYears() != null ? request.getExperienceYears() : 0);
            lawyer.setCity(request.getCity());
            lawyer.setState(request.getState());
            lawyer.setRatingAvg(0.0);
            lawyer.setTotalReviews(0);
            lawyer.setIsVerified(false);
            
            lawyerRepository.save(lawyer);
        }
        
        // Authenticate and generate token
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);
        
        return new AuthResponse(jwt, user.getId(), user.getEmail(), user.getFullName(), user.getRole());
    }
    
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);
        
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return new AuthResponse(jwt, user.getId(), user.getEmail(), user.getFullName(), user.getRole());
    }
}

