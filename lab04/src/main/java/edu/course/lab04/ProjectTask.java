package edu.course.lab04;

public class ProjectTask {
    private final String title;
    private final int estimatedHours;

    public ProjectTask(String title, int estimatedHours) {
        this.title = title;
        this.estimatedHours = estimatedHours;
    }

    public String getTitle() { return title; }
    public int getEstimatedHours() { return estimatedHours; }
}