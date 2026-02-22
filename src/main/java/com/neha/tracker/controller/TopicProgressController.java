package com.neha.tracker.controller;

import com.neha.tracker.model.DashboardStats;
import com.neha.tracker.model.TopicProgress;
import com.neha.tracker.service.TopicProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topics")
@CrossOrigin
public class TopicProgressController {

    @Autowired
    private TopicProgressService topicProgressService;

    @PostMapping
    public TopicProgress add(@RequestBody TopicProgress topic){
        return topicProgressService.addTopicProgress(topic);
    }

    @GetMapping("/user/{userId}")
    public List<TopicProgress> getUserTopics(@PathVariable Long userId){
        return topicProgressService.getTopicsByUser(userId);
    }

    @GetMapping("/weak/{userId}")
    public List<TopicProgress> getWeakTopics(@PathVariable Long userId){
        return topicProgressService.getWeakTopics(userId);
    }

    @GetMapping("/dashboard/{userId}")
    public DashboardStats getDashboard(@PathVariable Long userId){
        return topicProgressService.getDashboardStats(userId);
    }
}
