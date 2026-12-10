package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PriorityPolicyTest {

    @Test
    public void testEffortPriorityPolicy() {
        PriorityPolicy policy = new EffortPriorityPolicy();
        ProjectTask task = new ProjectTask("T1", "Task 1", 10);
        assertEquals(10, policy.calculatePriority(task));
    }

    @Test
    public void testEffortPriorityPolicyWithDifferentHours() {
        PriorityPolicy policy = new EffortPriorityPolicy();
        ProjectTask task1 = new ProjectTask("T1", "Task 1", 5);
        ProjectTask task2 = new ProjectTask("T2", "Task 2", 15);
        
        assertTrue(policy.calculatePriority(task2) > policy.calculatePriority(task1));
    }

    @Test
    public void testStatusPriorityPolicy() {
        PriorityPolicy policy = new StatusPriorityPolicy();
        
        ProjectTask todoTask = new ProjectTask("T1", "Task 1", 5);
        assertEquals(2, policy.calculatePriority(todoTask));
        
        todoTask.changeStatus(TaskStatus.IN_PROGRESS);
        assertEquals(3, policy.calculatePriority(todoTask));
        
        todoTask.changeStatus(TaskStatus.DONE);
        assertEquals(1, policy.calculatePriority(todoTask));
    }

    @Test
    public void testTaskPrioritizerWithEffortPolicy() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        
        ProjectTask task1 = new ProjectTask("T1", "Task 1", 5);
        ProjectTask task2 = new ProjectTask("T2", "Task 2", 10);
        
        ProjectTask morePriority = prioritizer.chooseMorePriority(task1, task2);
        assertEquals("T2", morePriority.getId());
    }

    @Test
    public void testTaskPrioritizerWithStatusPolicy() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());
        
        ProjectTask task1 = new ProjectTask("T1", "Task 1", 5);
        ProjectTask task2 = new ProjectTask("T2", "Task 2", 10);
        task2.changeStatus(TaskStatus.IN_PROGRESS);
        
        ProjectTask morePriority = prioritizer.chooseMorePriority(task1, task2);
        assertEquals("T2", morePriority.getId());
    }

    @Test
    public void testStrategyReplacement() {
        ProjectTask task1 = new ProjectTask("T1", "Task 1", 20);
        ProjectTask task2 = new ProjectTask("T2", "Task 2", 10);
        task2.changeStatus(TaskStatus.IN_PROGRESS);
        
        // С политикой по усилиям - task1 приоритетнее (20 > 10)
        TaskPrioritizer effortPrioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        assertEquals("T1", effortPrioritizer.chooseMorePriority(task1, task2).getId());
        
        // С политикой по статусу - task2 приоритетнее (IN_PROGRESS > TODO)
        TaskPrioritizer statusPrioritizer = new TaskPrioritizer(new StatusPriorityPolicy());
        assertEquals("T2", statusPrioritizer.chooseMorePriority(task1, task2).getId());
    }

    @Test
    public void testNullTaskThrows() {
        PriorityPolicy policy = new EffortPriorityPolicy();
        assertThrows(IllegalArgumentException.class, () -> {
            policy.calculatePriority(null);
        });
    }
}