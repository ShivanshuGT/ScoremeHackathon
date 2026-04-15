package com.scoreme.hackathon;

public class Slot {
    public int id;
    public double[] capacity;
    public double[] used;

    public Slot(int id, double[] capacity) {
        this.id = id;
        this.capacity = capacity;
        this.used = new double[capacity.length];
    }

    public boolean canFit(Task t) {
        for (int i = 0; i < capacity.length; i++) {
            if (used[i] + t.resources[i] > capacity[i]) return false;
        }
        return true;
    }

    public void addTask(Task t) {
        for (int i = 0; i < capacity.length; i++) {
            used[i] += t.resources[i];
        }
    }

    public void removeTask(Task t) {
        for (int i = 0; i < capacity.length; i++) {
            used[i] -= t.resources[i];
        }
    }
}
