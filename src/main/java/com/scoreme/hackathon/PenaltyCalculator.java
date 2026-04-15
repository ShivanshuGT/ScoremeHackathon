package com.scoreme.hackathon;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PenaltyCalculator {

    public static double compute(
            Map<String, Integer> assignment,
            Map<String, Task> tasks,
            List<Slot> slots,
            double alpha, double beta, double gamma) {

        double base = 0, sla = 0;

        for (String id : assignment.keySet()) {
            Task t = tasks.get(id);
            int s = assignment.get(id);

            base += t.weight * s;
            sla += t.weight * ((double)(s - t.l) / (t.u - t.l + 1));
        }

        // imbalance
        double avg = 0;
        List<Double> utils = new ArrayList<>();

        for (Slot slot : slots) {
            double u = slot.used[0] / slot.capacity[0]; // CPU-based
            utils.add(u);
            avg += u;
        }
        avg /= slots.size();

        double imbalance = 0;
        for (double u : utils) {
            imbalance += Math.pow(u - avg, 2);
        }

        // GPU fragmentation
        double gpuPenalty = 0;
        for (Slot slot : slots) {
            double used = slot.used[2];
            double cap = slot.capacity[2];
            if (used > 0) {
                gpuPenalty += (1 - used / cap);
            }
        }

        return base + alpha * sla + beta * imbalance + gamma * gpuPenalty;
    }
}
