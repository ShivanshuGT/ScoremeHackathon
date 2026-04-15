package com.scoreme.hackathon;

import java.util.List;
import java.util.Map;

public class RepairEngine {

    public static boolean repair(
            Task t,
            Map<String, Integer> assignment,
            List<Slot> slots,
            Map<String, Task> tasks) {

        for (String conflictId : t.conflicts) {
            if (!assignment.containsKey(conflictId)) continue;

            Task other = tasks.get(conflictId);
            int currentSlot = assignment.get(conflictId);

            for (Slot s : slots) {
                if (s.id >= other.l && s.id <= other.u && s.canFit(other)) {

                    slots.get(currentSlot).removeTask(other);
                    s.addTask(other);
                    assignment.put(other.id, s.id);

                    return true;
                }
            }
        }
        return false;
    }
}
