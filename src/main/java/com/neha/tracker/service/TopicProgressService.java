package com.neha.tracker.service;

import com.neha.tracker.model.DashboardStats;
import com.neha.tracker.model.TopicProgress;
import com.neha.tracker.repository.TopicProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicProgressService {

    @Autowired
    private TopicProgressRepository topicProgressRepository;

    public List<TopicProgress> getTopicsByUser(Long userId){
        return topicProgressRepository.findByUserId(userId);
    }

    public List<TopicProgress> getWeakTopics(Long userId){
        return topicProgressRepository.findByUserIdAndStatus(userId, "Weak");
    }

    public TopicProgress addTopicProgress(TopicProgress topicProgress){

        double accuracy = 0;

        if(topicProgress.getAttempted() > 0){
            accuracy = ((double) topicProgress.getCorrect() / topicProgress.getAttempted()) * 100;
        }

        topicProgress.setAccuracy(accuracy);

        if(accuracy >= 70){
            topicProgress.setStatus("Strong");
        }
        else if(accuracy >= 50){
            topicProgress.setStatus("Medium");
        }
        else{
            topicProgress.setStatus("Weak");
        }

        return topicProgressRepository.save(topicProgress);
    }
    public DashboardStats getDashboardStats(Long userId){

        List<TopicProgress> topics = topicProgressRepository.findByUserId(userId);

        long strong = topics.stream().filter(t -> t.getStatus().equals("Strong")).count();
        long medium = topics.stream().filter(t -> t.getStatus().equals("Medium")).count();
        long weak = topics.stream().filter(t -> t.getStatus().equals("Weak")).count();

        double avgAccuracy = topics.stream()
                .mapToDouble(TopicProgress::getAccuracy)
                .average()
                .orElse(0);

        return new DashboardStats(topics.size(), strong, medium, weak, avgAccuracy);
    }
}