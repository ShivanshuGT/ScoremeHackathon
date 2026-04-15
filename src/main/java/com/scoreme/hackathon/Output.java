package com.scoreme.hackathon;


import java.util.Map;

public class Output {
    Map<String, Integer> assignment;
    double penalty;

    public Map<String, Integer> getAssignment() {
        return assignment;
    }

    public void setAssignment(Map<String, Integer> assignment) {
        this.assignment = assignment;
    }

    public double getPenalty() {
        return penalty;
    }

    public void setPenalty(double penalty) {
        this.penalty = penalty;
    }
}
