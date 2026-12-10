package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class IssueRegistry {
    private final Map<IssueId, ProjectTask> issues = new HashMap<>();

    public void addOrReplace(IssueId key, ProjectTask task) {
        if (key == null || task == null) {
            throw new IllegalArgumentException("Ключ и задача не могут быть null");
        }
        issues.put(key, task);
    }

    public ProjectTask get(IssueId key) {
        return issues.get(key);
    }

    public boolean remove(IssueId key) {
        return issues.remove(key) != null;
    }

    public boolean contains(IssueId key) {
        return issues.containsKey(key);
    }

    public int size() {
        return issues.size();
    }
}