package com.scoreme.hackathon;

import java.util.HashSet;
import java.util.Set;

public class Task {
    public String id;
    public double[] resources; // CPU, RAM, GPU, Network
    public int l, u;
    public double weight;
    public Set<String> conflicts;

    public Task(String id, double[] resources, int l, int u, double weight) {
        this.id = id;
        this.resources = resources;
        this.l = l;
        this.u = u;
        this.weight = weight;
        this.conflicts = new HashSet<>();
    }
}
