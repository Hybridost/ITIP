package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Задача не может быть null");
        }
        
        switch (task.getStatus()) {
            case IN_PROGRESS:
                return 3; // Наивысший приоритет
            case TODO:
                return 2; // Средний приоритет
            case DONE:
                return 1; // Наименьший приоритет
            default:
                throw new IllegalArgumentException("Неизвестный статус задачи");
        }
    }
}