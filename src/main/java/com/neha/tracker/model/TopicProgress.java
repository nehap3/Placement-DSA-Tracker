package com.neha.tracker.model;

import jakarta.persistence.*;

@Entity
public class TopicProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String topicName;
    private int attempted;
    private int correct;

    private double accuracy;
    private String status;

    @ManyToOne
    private User user;

    public Long getId() { return id; }

    public String getTopicName() { return topicName; }
    public void setTopicName(String topicName) { this.topicName = topicName; }

    public int getAttempted() { return attempted; }
    public void setAttempted(int attempted) { this.attempted = attempted; }

    public int getCorrect() { return correct; }
    public void setCorrect(int correct) { this.correct = correct; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public double getAccuracy() { return accuracy; }
    public void setAccuracy(double accuracy) { this.accuracy = accuracy; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}