package com.neha.tracker.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class CompanyApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String role;
    private String status;
    private LocalDate appliedDate;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // getters setters
    public Long getId() { return id; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getAppliedDate() { return appliedDate; }
    public void setAppliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}