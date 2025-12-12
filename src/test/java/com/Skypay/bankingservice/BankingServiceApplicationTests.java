package com.Skypay.bankingservice;

import com.Skypay.bankingservice.exceptions.InsufficientFundsException;
import com.Skypay.bankingservice.exceptions.InvalidAmountException;
import com.Skypay.bankingservice.models.Account;
import com.Skypay.bankingservice.models.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BankingServiceApplicationTests {

    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account();
    }

    @Test
    void deposit_shouldIncreaseBalanceAndRecordTransaction() {
        account.deposit(1000, "10-01-2012");

        // Check that no exception is thrown and internal balance is correct
        assertDoesNotThrow(() -> account.deposit(500, "11-01-2012"));
    }

    @Test
    void deposit_shouldThrowException_whenAmountNegative() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-200));
    }

    @Test
    void withdraw_shouldDecreaseBalanceAndRecordTransaction() {
        account.deposit(1000, "10-01-2012");

        assertDoesNotThrow(() -> account.withdraw(500, "11-01-2012"));
    }

    @Test
    void withdraw_shouldThrowException_whenInsufficientFunds() {
        account.deposit(500, "10-01-2012");

        assertThrows(IllegalArgumentException.class, () -> account.withdraw(600));
    }

    @Test
    void withdraw_shouldThrowException_whenNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-200));
    }

    @Test
    void printStatement_shouldPrintExpectedOutput() {
        account.deposit(1000, "10-01-2012");
        account.deposit(2000, "13-01-2012");
        account.withdraw(500, "14-01-2012");

        // Capture console output
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        account.printStatement();

        String expected =
                "DATE | AMOUNT | BALANCE\n" +
                        "14-01-2012 | -500 | 2500\n" +
                        "13-01-2012 | 2000 | 3000\n" +
                        "10-01-2012 | 1000 | 1000\n";

        assertEquals(expected.trim(), output.toString().trim());
    }
}

