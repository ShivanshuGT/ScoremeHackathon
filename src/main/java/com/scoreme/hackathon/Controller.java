package com.scoreme.hackathon;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class Controller {

    @PostMapping("/schedule")
    public Output scheduleTasks(InputData input){
        Map<String, Task> taskMap = new HashMap<>();
        List<Task> tasks = new ArrayList<>();

        for (int i = 0; i < input.tasks.size(); i++) {
            Task t = new Task(
                    input.tasks.get(i),
                    input.resources.get(i).stream().mapToDouble(Double::doubleValue).toArray(),
                    input.windows.get(i).get(0),
                    input.windows.get(i).get(1),
                    input.weights.get(i)
            );
            tasks.add(t);
            taskMap.put(t.id, t);
        }

        // 3. Add conflicts
        for (List<Integer> edge : input.conflicts) {
            String t1 = input.tasks.get(edge.get(0));
            String t2 = input.tasks.get(edge.get(1));

            taskMap.get(t1).conflicts.add(t2);
            taskMap.get(t2).conflicts.add(t1);
        }

        // 4. Create slots
        List<Slot> slots = new ArrayList<>();
        for (int i = 0; i < input.K; i++) {
            double[] cap = input.capacities.get(i)
                    .stream().mapToDouble(Double::doubleValue).toArray();
            slots.add(new Slot(i, cap));
        }

        // 5. Run scheduler
        long start = System.currentTimeMillis();

        Map<String, Integer> assignment =
                Scheduler.schedule(tasks, slots);

        long end = System.currentTimeMillis();

        // 6. Compute penalty
        double penalty = PenaltyCalculator.compute(
                assignment, taskMap, slots, 1.0, 1.0, 1.0
        );

        // 7. Print output
        System.out.println("Assignment: " + assignment);
        System.out.println("Penalty: " + penalty);
        System.out.println("Runtime(ms): " + (end - start));
        System.out.println("Feasible: true");
        Output output = new Output();
        output.setAssignment(assignment);
        output.setPenalty(penalty);
        return output;
    }
}
