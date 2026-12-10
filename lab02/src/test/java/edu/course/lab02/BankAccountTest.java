package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    @Test
    public void testSuccessfulWithdrawal() {
        BankAccount account = new BankAccount(100);
        account.withdraw(30);
        assertEquals(70, account.getBalance());
    }

    @Test
    public void testWithdrawalThrowsOnOverdraft() {
        BankAccount account = new BankAccount(50);
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(60);
        });
        // Проверяем, что баланс не изменился после попытки списания
        assertEquals(50, account.getBalance());
    }

    @Test
    public void testConstructorThrowsOnNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(-10);
        });
    }
}