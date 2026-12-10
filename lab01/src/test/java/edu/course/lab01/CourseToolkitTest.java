// запуск .\mvnw.cmd -pl lab01 test

package edu.course.lab01;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseToolkitTest {

    // === ПОДГОТОВИТЕЛЬНАЯ ЧАСТЬ ===
    @Test
    public void returnsTrueForPositiveEvenNumber() {
        assertTrue(CourseToolkit.isEven(4));
    }

    @Test
    public void returnsFalseForPositiveOddNumber() {
        assertFalse(CourseToolkit.isEven(5));
    }

    @Test
    public void returnsTrueForNegativeEvenNumber() {
        assertTrue(CourseToolkit.isEven(-8));
    }

    // === ОБЯЗАТЕЛЬНОЕ ЗАДАНИЕ: isPrime (минимум 4 теста) ===
    @Test
    public void isPrimeReturnsFalseForLessThanTwo() {
        assertFalse(CourseToolkit.isPrime(1));
        assertFalse(CourseToolkit.isPrime(0));
        assertFalse(CourseToolkit.isPrime(-5));
    }

    @Test
    public void isPrimeReturnsTrueForTwo() {
        assertTrue(CourseToolkit.isPrime(2));
    }

    @Test
    public void isPrimeReturnsFalseForCompositeNumbers() {
        assertFalse(CourseToolkit.isPrime(4));
        assertFalse(CourseToolkit.isPrime(15));
        assertFalse(CourseToolkit.isPrime(27));
    }

    @Test
    public void isPrimeReturnsFalseForSquaresOfPrimes() {
        assertFalse(CourseToolkit.isPrime(9));   // 3 * 3
        assertFalse(CourseToolkit.isPrime(25));  // 5 * 5
        assertFalse(CourseToolkit.isPrime(49));  // 7 * 7
    }

    // === ОБЯЗАТЕЛЬНОЕ ЗАДАНИЕ: isPalindrome (минимум 3 теста) ===
    @Test
    public void isPalindromeReturnsTrueForValidPalindrome() {
        assertTrue(CourseToolkit.isPalindrome("madam"));
        assertTrue(CourseToolkit.isPalindrome("a"));
    }

    @Test
    public void isPalindromeReturnsFalseForNonPalindrome() {
        assertFalse(CourseToolkit.isPalindrome("hello"));
        assertFalse(CourseToolkit.isPalindrome("Madam")); // регистр важен
    }

    @Test
    public void isPalindromeThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            CourseToolkit.isPalindrome(null);
        });
    }

    // === ОБЯЗАТЕЛЬНОЕ ЗАДАНИЕ: average (обычный, отрицательный, ошибочный) ===
    @Test
    public void averageReturnsCorrectForNormalArray() {
        assertEquals(3.0, CourseToolkit.average(new int[]{1, 2, 3, 4, 5}), 0.001);
    }

    @Test
    public void averageReturnsCorrectForNegativeArray() {
        assertEquals(-2.0, CourseToolkit.average(new int[]{-1, -2, -3}), 0.001);
    }

    @Test
    public void averageThrowsForNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            CourseToolkit.average(null);
        });
    }

    @Test
    public void averageThrowsForEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            CourseToolkit.average(new int[]{});
        });
    }
}