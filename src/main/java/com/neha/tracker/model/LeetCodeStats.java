package com.neha.tracker.model;

public class LeetCodeStats {
    private int easy;
    private int medium;
    private int hard;
    private int totalActiveDays;
    private int advancedTopicsCount;
    private int intermediateTopicsCount;
    private int fundamentalTopicsCount;

    public LeetCodeStats(int easy, int medium, int hard, int totalActiveDays, int advancedTopicsCount,
            int intermediateTopicsCount, int fundamentalTopicsCount) {
        this.easy = easy;
        this.medium = medium;
        this.hard = hard;
        this.totalActiveDays = totalActiveDays;
        this.advancedTopicsCount = advancedTopicsCount;
        this.intermediateTopicsCount = intermediateTopicsCount;
        this.fundamentalTopicsCount = fundamentalTopicsCount;
    }

    public int getEasy() {
        return easy;
    }

    public int getMedium() {
        return medium;
    }

    public int getHard() {
        return hard;
    }

    public int getTotalActiveDays() {
        return totalActiveDays;
    }

    public int getAdvancedTopicsCount() {
        return advancedTopicsCount;
    }

    public int getIntermediateTopicsCount() {
        return intermediateTopicsCount;
    }

    public int getFundamentalTopicsCount() {
        return fundamentalTopicsCount;
    }
}