package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountPolicyTest {

    @Test
    public void testNoDiscount() {
        DiscountPolicy policy = new NoDiscount();
        assertEquals(100.0, policy.apply(100.0), 0.001);
    }

    @Test
    public void testPercentDiscount() {
        DiscountPolicy policy = new PercentDiscount(20);
        assertEquals(80.0, policy.apply(100.0), 0.001);
    }

    @Test
    public void testPriceCalculatorWithPolicyReplacement() {
        PriceCalculator calculator = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calculator.calculate(100.0), 0.001);

        // Заменяем политику - создаем новый калькулятор с другой политикой
        calculator = new PriceCalculator(new PercentDiscount(20));
        assertEquals(80.0, calculator.calculate(100.0), 0.001);
    }

    @Test
    public void testNegativePriceThrows() {
        DiscountPolicy policy = new NoDiscount();
        assertThrows(IllegalArgumentException.class, () -> {
            policy.apply(-10.0);
        });
    }

    @Test
    public void testInvalidPercentThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            new PercentDiscount(150);
        });
    }
}