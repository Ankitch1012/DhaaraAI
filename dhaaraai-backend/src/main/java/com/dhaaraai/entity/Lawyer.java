package com.dhaaraai.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "lawyers")
public class Lawyer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @Column(nullable = false)
    private String barCouncilNumber;
    
    @Column(columnDefinition = "TEXT")
    private String bio;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "lawyer_specializations", 
                     joinColumns = @JoinColumn(name = "lawyer_id"))
    @Column(name = "specialization")
    private Set<String> specializations = new HashSet<>();
    
    @Column(nullable = false)
    private Integer experienceYears = 0;
    
    @Column(nullable = false)
    private Double ratingAvg = 0.0;
    
    @Column(nullable = false)
    private Integer totalReviews = 0;
    
    @Column(nullable = false)
    private Boolean isVerified = false;
    
    private String city;
    
    private String state;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public Lawyer() {}
    
    public Lawyer(Long id, User user, String barCouncilNumber, String bio, Set<String> specializations, 
                  Integer experienceYears, Double ratingAvg, Integer totalReviews, Boolean isVerified, 
                  String city, String state, LocalDateTime createdAt) {
        this.id = id;
        this.user = user;
        this.barCouncilNumber = barCouncilNumber;
        this.bio = bio;
        this.specializations = specializations;
        this.experienceYears = experienceYears;
        this.ratingAvg = ratingAvg;
        this.totalReviews = totalReviews;
        this.isVerified = isVerified;
        this.city = city;
        this.state = state;
        this.createdAt = createdAt;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getBarCouncilNumber() { return barCouncilNumber; }
    public void setBarCouncilNumber(String barCouncilNumber) { this.barCouncilNumber = barCouncilNumber; }
    
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    
    public Set<String> getSpecializations() { return specializations; }
    public void setSpecializations(Set<String> specializations) { this.specializations = specializations; }
    
    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }
    
    public Double getRatingAvg() { return ratingAvg; }
    public void setRatingAvg(Double ratingAvg) { this.ratingAvg = ratingAvg; }
    
    public Integer getTotalReviews() { return totalReviews; }
    public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }
    
    public Boolean getIsVerified() { return isVerified; }
    public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
