package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProjectTaskTest {

    @Test
    public void testValidTaskCreation() {
        ProjectTask task = new ProjectTask("TASK-1", "Fix bug", 5);
        assertEquals("TASK-1", task.getId());
        assertEquals("Fix bug", task.getTitle());
        assertEquals(5, task.getEstimatedHours());
        assertEquals(TaskStatus.TODO, task.getStatus());
        assertFalse(task.isCompleted());
    }

    @Test
    public void testConstructorThrowsOnInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask("", "Valid Title", 5);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask(null, "Valid Title", 5);
        });
    }

    @Test
    public void testConstructorThrowsOnInvalidHours() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProjectTask("TASK-2", "Valid Title", 0);
        });
    }

    @Test
    public void testChangeStatusAndCompletion() {
        ProjectTask task = new ProjectTask("TASK-3", "Write tests", 3);
        task.changeStatus(TaskStatus.IN_PROGRESS);
        assertFalse(task.isCompleted());
        
        task.changeStatus(TaskStatus.DONE);
        assertTrue(task.isCompleted());
    }

    @Test
    public void testAddEstimatedHours() {
        ProjectTask task = new ProjectTask("TASK-4", "Refactor", 10);
        task.addEstimatedHours(5);
        assertEquals(15, task.getEstimatedHours());
    }

    @Test
    public void testAddEstimatedHoursThrowsOnNonPositive() {
        ProjectTask task = new ProjectTask("TASK-5", "Design", 8);
        assertThrows(IllegalArgumentException.class, () -> {
            task.addEstimatedHours(-2);
        });
    }
}