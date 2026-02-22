package com.neha.tracker.service;

import com.neha.tracker.model.ApplicationStats;
import com.neha.tracker.model.CompanyApplication;
import com.neha.tracker.repository.CompanyApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyApplicationService {

    @Autowired
    private CompanyApplicationRepository repository;

    public CompanyApplication addApplication(CompanyApplication app){
        return repository.save(app);
    }

    public List<CompanyApplication> getApplications(Long userId){
        return repository.findByUserId(userId);
    }
    public ApplicationStats getStats(Long userId){

        List<CompanyApplication> apps = repository.findByUserId(userId);

        long applied = apps.stream().filter(a -> a.getStatus().equals("Applied")).count();
        long oa = apps.stream().filter(a -> a.getStatus().equals("OA")).count();
        long interview = apps.stream().filter(a -> a.getStatus().equals("Interview")).count();
        long rejected = apps.stream().filter(a -> a.getStatus().equals("Rejected")).count();
        long selected = apps.stream().filter(a -> a.getStatus().equals("Selected")).count();

        return new ApplicationStats(apps.size(), applied, oa, interview, rejected, selected);
    }
}