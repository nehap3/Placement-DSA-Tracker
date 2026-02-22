package com.neha.tracker.repository;

import com.neha.tracker.model.CompanyApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyApplicationRepository extends JpaRepository<CompanyApplication, Long> {

    List<CompanyApplication> findByUserId(Long userId);
    List<CompanyApplication> findByUserIdAndStatus(Long userId, String status);

}