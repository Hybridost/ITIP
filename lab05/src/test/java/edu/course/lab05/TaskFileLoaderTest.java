package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskFileLoaderTest {

    private final TaskFileLoader loader = new TaskFileLoader();

    // --- Тест 1: Корректный файл ---
    @Test
    public void testValidFile(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "id;title;category;estimatedHours;status",
            "T-101;Prepare release;backend;8;READY",
            "T-102;Fix bug;frontend;4;DONE"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        
        assertEquals(2, result.getTasks().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("T-101", result.getTasks().get(0).getId());
        assertEquals("Prepare release", result.getTasks().get(0).getTitle());
        assertEquals("backend", result.getTasks().get(0).getCategory());
        assertEquals(8, result.getTasks().get(0).getEstimatedHours());
        assertEquals(TaskStatus.READY, result.getTasks().get(0).getStatus());
    }

    // --- Тест 2: Кириллица / Unicode ---
    @Test
    public void testCyrillicAndUnicode(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "id;title;category;estimatedHours;status",
            "T-101;Подготовить релиз;бэкенд;8;READY",
            "T-102;Исправить ошибку;фронтенд;4;DONE",
            "T-103;测试任务;测试;2;TODO"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        
        assertEquals(3, result.getTasks().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("Подготовить релиз", result.getTasks().get(0).getTitle());
        assertEquals("бэкенд", result.getTasks().get(0).getCategory());
        assertEquals("测试任务", result.getTasks().get(2).getTitle());
    }

    // --- Тест 3: Пустое поле ---
    @Test
    public void testEmptyField(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "id;title;category;estimatedHours;status",
            "T-101;;backend;8;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        
        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("title", result.getErrors().get(0).getField());
    }

    // --- Тест 4: Неправильное число ---
    @Test
    public void testInvalidNumber(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "id;title;category;estimatedHours;status",
            "T-101;Task;backend;abc;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        
        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("estimatedHours", result.getErrors().get(0).getField());
        assertTrue(result.getErrors().get(0).getMessage().contains("abc"));
    }

    // --- Тест 5: Неизвестный статус ---
    @Test
    public void testUnknownStatus(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "id;title;category;estimatedHours;status",
            "T-101;Task;backend;8;UNKNOWN_STATUS"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        
        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
        assertTrue(result.getErrors().get(0).getMessage().contains("UNKNOWN_STATUS"));
    }

    // --- Тест 6: Неправильное число столбцов ---
    @Test
    public void testWrongColumnCount(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "id;title;category;estimatedHours;status",
            "T-101;Task;backend;8"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);
        
        assertEquals(0, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("structure", result.getErrors().get(0).getField());
    }

    // --- Тест 7: Корректные и ошибочные строки вместе ---
    @Test
    public void testMixedValidAndInvalidRows(@TempDir Path tempDir) throws IOException {
    Path file = tempDir.resolve("tasks.csv");
    Files.write(file, List.of(
        "id;title;category;estimatedHours;status",
        "T-101;Valid task;backend;8;READY",
        "T-102;Bad hours;frontend;abc;DONE",
        "T-103;Another valid;backend;4;TODO",
        "T-104;Bad status;backend;2;INVALID"
    ), StandardCharsets.UTF_8);

    LoadResult result = loader.load(file);
    
    // Выводим информацию об ошибках для отладки
    for (ValidationError error : result.getErrors()) {
        System.err.println("Error at line " + error.getLineNumber() + ": " + error.getField() + " - " + error.getMessage());
    }
    
    assertEquals(2, result.getTasks().size());
    assertEquals(2, result.getErrors().size());
    }
    // --- Тест 8: Отсутствующий файл ---
    @Test
    public void testMissingFile() {
        Path nonExistent = Path.of("non_existent_file.csv");
        
        assertThrows(DataLoadingException.class, () -> {
            loader.load(nonExistent);
        });
    }

    // --- Тест 9: Проверка сохранения причины исключения ---
    @Test
    public void testExceptionCausePreserved(@TempDir Path tempDir) {
        Path nonExistent = tempDir.resolve("missing.csv");
        
        try {
            loader.load(nonExistent);
            fail("Ожидалось исключение DataLoadingException");
        } catch (DataLoadingException e) {
            assertNotNull(e.getCause(), "Причина исключения должна быть сохранена");
            assertTrue(e.getCause() instanceof IOException, "Причина должна быть IOException");
        }
    }

    // --- Тест 10: Пустой файл ---
    @Test
    public void testEmptyFile(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("empty.csv");
        Files.write(file, List.of(), StandardCharsets.UTF_8);

        assertThrows(DataLoadingException.class, () -> {
            loader.load(file);
        });
    }

    // --- Тест 11: Неверный заголовок ---
    @Test
    public void testInvalidHeader(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("tasks.csv");
        Files.write(file, List.of(
            "wrong;header;format",
            "T-101;Task;backend;8;READY"
        ), StandardCharsets.UTF_8);

        assertThrows(DataLoadingException.class, () -> {
            loader.load(file);
        });
    }
}