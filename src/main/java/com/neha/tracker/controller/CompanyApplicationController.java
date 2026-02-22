package com.neha.tracker.controller;

import com.neha.tracker.model.ApplicationStats;
import com.neha.tracker.model.CompanyApplication;
import com.neha.tracker.service.CompanyApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin
public class CompanyApplicationController

{
    @Autowired
    private CompanyApplicationService service;

    @PostMapping
    public CompanyApplication add(@RequestBody CompanyApplication app){
        return service.addApplication(app);
    }

    @GetMapping("/user/{userId}")
    public List<CompanyApplication> get(@PathVariable Long userId){
        return service.getApplications(userId);
    }
    @GetMapping("/stats/{userId}")
    public ApplicationStats stats(@PathVariable Long userId){
        return service.getStats(userId);
    }
}