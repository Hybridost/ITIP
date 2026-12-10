package edu.course.lab04;

import java.util.Objects;

// Этот класс нарушает правило неизменяемости ключа. Используется ТОЛЬКО для демонстрации проблемы.
public class MutableIssueId {
    private String projectCode;
    private int number;

    public MutableIssueId(String projectCode, int number) {
        this.projectCode = projectCode;
        this.number = number;
    }

    public void setNumber(int number) { this.number = number; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MutableIssueId that = (MutableIssueId) o;
        return number == that.number && Objects.equals(projectCode, that.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }
}