package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class IssueRegistryTest {

    // --- Базовые операции ---
    @Test
    public void testBasicOperations() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id = new IssueId("PROJ", 1);
        ProjectTask task = new ProjectTask("Fix bug", 5);

        registry.addOrReplace(id, task);
        assertEquals(1, registry.size());
        assertTrue(registry.contains(id));
        assertEquals("Fix bug", registry.get(id).getTitle());

        assertTrue(registry.remove(id));
        assertEquals(0, registry.size());
        assertNull(registry.get(id));
    }

    // --- Эксперимент 1: Логическое равенство ---
    @Test
    public void testLogicalEqualityLookup() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id1 = new IssueId("PROJ", 1);
        registry.addOrReplace(id1, new ProjectTask("Task 1", 2));

        IssueId id2 = new IssueId("PROJ", 1); // Другой экземпляр, но логически равен
        assertNotNull(registry.get(id2), "Поиск по логически равному ключу должен находить значение");
    }

    // --- Эксперимент 2: Замена не увеличивает размер ---
    @Test
    public void testReplaceDoesNotIncreaseSize() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id = new IssueId("PROJ", 1);
        
        registry.addOrReplace(id, new ProjectTask("Task 1", 2));
        registry.addOrReplace(id, new ProjectTask("Task 1 Updated", 5));
        
        assertEquals(1, registry.size(), "Повторное добавление не должно увеличивать размер");
        assertEquals("Task 1 Updated", registry.get(id).getTitle());
    }

    // --- Эксперимент 3: Коллизия hashCode ---
    @Test
    public void testCollisionWithSameHashCode() {
        // Создаем ключи с намеренно одинаковым hashCode, но разными equals
        Map<Object, String> map = new HashMap<>();
        
        Object key1 = new Object() {
            @Override public int hashCode() { return 42; }
            @Override public boolean equals(Object o) { return this == o; }
        };
        Object key2 = new Object() {
            @Override public int hashCode() { return 42; } // Та же хеш-сумма!
            @Override public boolean equals(Object o) { return this == o; }
        };

        map.put(key1, "Value 1");
        map.put(key2, "Value 2");

        assertEquals(2, map.size(), "Коллизия не должна перезаписывать неравные ключи");
        assertEquals("Value 1", map.get(key1));
        assertEquals("Value 2", map.get(key2));
    }

    // --- Эксперимент 4: equals с null и другим типом ---
    @Test
    public void testEqualsWithNullAndDifferentType() {
        IssueId id = new IssueId("PROJ", 1);
        assertFalse(id.equals(null), "Сравнение с null должно возвращать false");
        assertFalse(id.equals("PROJ-1"), "Сравнение с другим типом должно возвращать false");
    }

    // --- Эксперимент 5: Проблема изменяемого ключа ---
    @Test
    public void testMutableKeyProblem() {
        // Используем HashMap напрямую для наглядности
        Map<MutableIssueId, String> map = new HashMap<>();
        MutableIssueId key = new MutableIssueId("PROJ", 1);
        
        map.put(key, "Task Data");
        assertEquals("Task Data", map.get(key));

        // МУТИРУЕМ ключ после добавления в карту!
        key.setNumber(2); 

        // Поиск ломается, потому что хеш-код изменился, и мы ищем не в той "корзине"
        assertNull(map.get(key), "После изменения поля поиск перестает работать");
        
        // Даже если создать новый ключ с исходными данными, он тоже не найдется 
        // (в старой корзине лежит объект, чей хеш теперь другой).
        assertNull(map.get(new MutableIssueId("PROJ", 1))); 
    }
}