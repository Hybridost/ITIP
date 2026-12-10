package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class TaskFileLoader {

    private static final String EXPECTED_HEADER = "id;title;category;estimatedHours;status";
    private static final int EXPECTED_FIELD_COUNT = 5;

    public LoadResult load(Path path) {
        if (path == null) {
            throw new DataLoadingException("Путь к файлу не может быть null", null);
        }

        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Невозможно прочитать файл: " + path, e);
        }

        if (lines.isEmpty()) {
            throw new DataLoadingException("Файл пуст: " + path, null);
        }

        // Проверка заголовка
        String header = lines.get(0).trim();
        if (!header.equals(EXPECTED_HEADER)) {
            throw new DataLoadingException(
                "Неверный заголовок файла. Ожидалось: '" + EXPECTED_HEADER + "', получено: '" + header + "'",
                null
            );
        }

        List<ProjectTask> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        // Обработка строк данных (начиная со строки 2, индекс 1)
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) {
                continue; // Пропускаем пустые строки
            }

            int lineNumber = i + 1; // Номер строки в файле (начиная с 1)
            
            try {
                ProjectTask task = parseLine(line, lineNumber);
                tasks.add(task);
            } catch (Exception e) {
                // Ошибка парсинга одной строки - добавляем в список ошибок
                String fieldName = determineField(e.getMessage());
                errors.add(new ValidationError(lineNumber, fieldName, e.getMessage()));
            }
        }

        return new LoadResult(tasks, errors);
    }

    private ProjectTask parseLine(String line, int lineNumber) {
        String[] fields = line.split(";", -1);
        
        if (fields.length != EXPECTED_FIELD_COUNT) {
            throw new IllegalArgumentException(
                "Неверное количество полей: ожидалось " + EXPECTED_FIELD_COUNT + ", получено " + fields.length
            );
        }

        String id = fields[0].trim();
        String title = fields[1].trim();
        String category = fields[2].trim();
        String hoursStr = fields[3].trim();
        String statusStr = fields[4].trim();

        // Проверка пустых полей
        if (id.isEmpty()) {
            throw new IllegalArgumentException("Поле 'id' не может быть пустым");
        }
        if (title.isEmpty()) {
            throw new IllegalArgumentException("Поле 'title' не может быть пустым");
        }
        if (category.isEmpty()) {
            throw new IllegalArgumentException("Поле 'category' не может быть пустым");
        }
        if (hoursStr.isEmpty()) {
            throw new IllegalArgumentException("Поле 'estimatedHours' не может быть пустым");
        }
        if (statusStr.isEmpty()) {
            throw new IllegalArgumentException("Поле 'status' не может быть пустым");
        }

        // Парсинг числа
        int estimatedHours;
        try {
            estimatedHours = Integer.parseInt(hoursStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неверное значение estimatedHours: '" + hoursStr + "'");
        }

        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("estimatedHours должно быть положительным: " + estimatedHours);
        }

        // Парсинг статуса
        TaskStatus status;
        try {
            status = TaskStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unknown status: '" + statusStr + "'");
        }

        return new ProjectTask(id, title, category, estimatedHours, status);
    }

    private String determineField(String message) {
        if (message.contains("id")) return "id";
        if (message.contains("title")) return "title";
        if (message.contains("category")) return "category";
        if (message.contains("estimatedHours")) return "estimatedHours";
        if (message.contains("status")) return "status";
        if (message.contains("количество полей")) return "structure";
        return "unknown";
    }
}