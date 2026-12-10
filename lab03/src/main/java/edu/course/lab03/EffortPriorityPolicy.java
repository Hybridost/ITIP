package edu.course.lab03;

public class EffortPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Задача не может быть null");
        }
        // Приоритет равен количеству часов (чем больше часов, тем выше приоритет)
        return task.getEstimatedHours();
    }
}