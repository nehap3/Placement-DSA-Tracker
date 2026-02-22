package com.neha.tracker.controller;

import com.neha.tracker.model.LeetCodeStats;
import com.neha.tracker.service.LeetCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/leetcode")
@CrossOrigin
public class LeetCodeController {

    @Autowired
    private LeetCodeService service;

    @GetMapping("/{username}")
    public LeetCodeStats stats(@PathVariable String username) throws Exception {
        return service.getStats(username);
    }
}
