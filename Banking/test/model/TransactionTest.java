package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import exception.InvalidAmountException;
import exception.InvalidTransactionException;
import java.math.BigDecimal;
import java.time.LocalDate;

class TransactionTest {

    @Test
    void shouldCreateValidTransaction() {
        LocalDate date = LocalDate.of(2026, 1, 1);

        Transaction transaction = new Transaction(
        		TransactionType.DEPOSIT, 
        		new BigDecimal("500"), 
        		date);

        assertEquals(TransactionType.DEPOSIT, transaction.getType());
        assertEquals(new BigDecimal("500"), transaction.getAmount());
        assertEquals(date, transaction.getDate());
    }

    @Test
    void shouldRejectNullTransactionType() {
        assertThrows(InvalidTransactionException.class, () -> {
            new Transaction(
            		null,
                    new BigDecimal("500"),
                    LocalDate.of(2026, 1, 1));
        });
    }

    @Test
    void shouldRejectZeroTransactionAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            new Transaction(
            		TransactionType.DEPOSIT,
                    BigDecimal.ZERO,
                    LocalDate.of(2026, 1, 1));
        });
    }

    @Test
    void shouldRejectNegativeTransactionAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            new Transaction(
            		TransactionType.DEPOSIT,
                    new BigDecimal("-100"),
                    LocalDate.of(2026, 1, 1));
        });
    }

    @Test
    void shouldRejectNullTransactionAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            new Transaction(
            		TransactionType.DEPOSIT,
                    null,
                    LocalDate.of(2026, 1, 1));
        });
    }

    @Test
    void shouldRejectNullTransactionDate() {
        assertThrows(InvalidTransactionException.class, () -> {
            new Transaction(TransactionType.DEPOSIT,
                    new BigDecimal("500"),
                    null);
        });
    }
}