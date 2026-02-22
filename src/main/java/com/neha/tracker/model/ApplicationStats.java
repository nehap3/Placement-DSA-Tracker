package com.neha.tracker.model;

public class ApplicationStats {

    private long total;
    private long applied;
    private long oa;
    private long interview;
    private long rejected;
    private long selected;

    public ApplicationStats(long total, long applied, long oa, long interview, long rejected, long selected){
        this.total = total;
        this.applied = applied;
        this.oa = oa;
        this.interview = interview;
        this.rejected = rejected;
        this.selected = selected;
    }

    public long getTotal() { return total; }
    public long getApplied() { return applied; }
    public long getOa() { return oa; }
    public long getInterview() { return interview; }
    public long getRejected() { return rejected; }
    public long getSelected() { return selected; }
}