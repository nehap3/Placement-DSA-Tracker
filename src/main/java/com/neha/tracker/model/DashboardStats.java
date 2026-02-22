package com.neha.tracker.model;

public class DashboardStats {

    private long total;
    private long strong;
    private long medium;
    private long weak;
    private double avgAccuracy;

    public DashboardStats(long total, long strong, long medium, long weak, double avgAccuracy) {
        this.total = total;
        this.strong = strong;
        this.medium = medium;
        this.weak = weak;
        this.avgAccuracy = avgAccuracy;
    }

    public long getTotal() { return total; }
    public long getStrong() { return strong; }
    public long getMedium() { return medium; }
    public long getWeak() { return weak; }
    public double getAvgAccuracy() { return avgAccuracy; }
}