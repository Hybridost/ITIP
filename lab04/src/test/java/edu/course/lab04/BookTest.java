package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    @Test
    public void testHashMapLookupWithDifferentInstances() {
        Map<Book, String> library = new HashMap<>();
        Book book1 = new Book("978-3-16-148410-0", "Clean Code");
        library.put(book1, "Shelf A");

        // Создаем ДРУГОЙ экземпляр с тем же ISBN
        Book book2 = new Book("978-3-16-148410-0", "Clean Code (2nd ed)");
        
        assertEquals("Shelf A", library.get(book2), "Поиск по логически равному ключу должен работать");
    }

    @Test
    public void testDifferentIsbnNotEqual() {
        Book book1 = new Book("111", "Book 1");
        Book book2 = new Book("222", "Book 2");
        assertNotEquals(book1, book2);
    }
}