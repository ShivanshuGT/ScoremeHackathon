package com.scoreme.hackathon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Scheduler {

    public static Map<String, Integer> schedule(
            List<Task> tasks,
            List<Slot> slots) {

        Map<String, Integer> assignment = new HashMap<>();
        Map<String, Task> taskMap = new HashMap<>();

        for (Task t : tasks) taskMap.put(t.id, t);

        // Sort tasks
        tasks.sort((a, b) -> {
            int degA = a.conflicts.size();
            int degB = b.conflicts.size();

            double pA = a.weight * (degA + 1);
            double pB = b.weight * (degB + 1);

            return Double.compare(pB, pA);
        });

        for (Task t : tasks) {

            List<Integer> candidates = new ArrayList<>();

            for (Slot s : slots) {
                if (s.id >= t.l && s.id <= t.u) {

                    boolean conflict = false;
                    for (String c : t.conflicts) {
                        if (assignment.containsKey(c) &&
                                assignment.get(c) == s.id) {
                            conflict = true;
                            break;
                        }
                    }

                    if (!conflict && s.canFit(t)) {
                        candidates.add(s.id);
                    }
                }
            }

            if (!candidates.isEmpty()) {
                int bestSlot = candidates.get(0);
                assignment.put(t.id, bestSlot);
                slots.get(bestSlot).addTask(t);
            } else {
                boolean repaired = RepairEngine.repair(t, assignment, slots, taskMap);
                if (!repaired) {
                    throw new RuntimeException("Infeasible assignment");
                }
            }
        }

        return assignment;
    }
}
