package edu.course.lab08;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PreparatoryExecutorTaskTest {

    @Test
    void testRunTasks() throws Exception {
        PreparatoryExecutorTask task = new PreparatoryExecutorTask();
        List<Integer> result = task.runTasks();
        assertEquals(List.of(10, 20, 30), result);
    }
}
