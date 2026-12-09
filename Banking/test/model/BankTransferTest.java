package model;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exception.InvalidAccountException;
import exception.InvalidAmountException;
import exception.InvalidTransactionException;
import exception.InsufficientFundsException;
import exception.FrozenAccountException;

class BankTransferTest {
    private static final LocalDate TEST_DATE = LocalDate.of(2026, 1, 1);

    private Bank bank;
    private Account checkingAccount;
    private Account savingsAccount;

    @BeforeEach
    void setUp() {
        bank = new Bank();

        Customer firstCustomer = bank.registerCustomer("İsmet", "Demir");
        Customer secondCustomer = bank.registerCustomer("Ali", "Veli");

        checkingAccount = bank.openAccount(firstCustomer.getCustomerID(), AccountType.CHECKING);
        savingsAccount = bank.openAccount(secondCustomer.getCustomerID(), AccountType.SAVINGS);

        checkingAccount.deposit(new BigDecimal("500"), TEST_DATE);
        savingsAccount.deposit(new BigDecimal("200"), TEST_DATE);
    }

// Helper functions
    private void assertAccountsUnchanged() {
        assertEquals(new BigDecimal("500"), checkingAccount.getBalance());
        assertEquals(new BigDecimal("200"), savingsAccount.getBalance());
        assertEquals(1, checkingAccount.getTransactionHistory().size());
        assertEquals(1, savingsAccount.getTransactionHistory().size());
    }

// Successful scenarios
    @Test
    void shouldTransferFromCheckingToSavings() {
        bank.transfer("CA0000001", "SA0000001", new BigDecimal("150"), TEST_DATE);

        assertEquals(new BigDecimal("350"), checkingAccount.getBalance());
        assertEquals(new BigDecimal("350"), savingsAccount.getBalance());
    }

    @Test
    void shouldTransferFromSavingsToChecking() {
        bank.transfer("SA0000001", "CA0000001", new BigDecimal("100"), TEST_DATE);

        assertEquals(new BigDecimal("100"), savingsAccount.getBalance());
        assertEquals(new BigDecimal("600"), checkingAccount.getBalance());
    }

    @Test
    void shouldRecordOutgoingTransferTransaction() {
        bank.transfer("CA0000001", "SA0000001", new BigDecimal("150"), TEST_DATE);

        assertEquals(2, checkingAccount.getTransactionHistory().size());

        Transaction transaction = checkingAccount.getTransactionHistory().get(1);

        assertEquals(TransactionType.TRANSFER_OUT, transaction.getType());
        assertEquals(new BigDecimal("150"), transaction.getAmount());
        assertEquals(TEST_DATE, transaction.getDate());
    }

    @Test
    void shouldRecordIncomingTransferTransaction() {
        bank.transfer("CA0000001", "SA0000001", new BigDecimal("150"), TEST_DATE);

        assertEquals(2, savingsAccount.getTransactionHistory().size());

        Transaction transaction = savingsAccount.getTransactionHistory().get(1);

        assertEquals(TransactionType.TRANSFER_IN, transaction.getType());
        assertEquals(new BigDecimal("150"), transaction.getAmount());
        assertEquals(TEST_DATE, transaction.getDate());
    }

    @Test
    void shouldTransferBetweenAccountsOfSameCustomer() {
        Customer customer = bank.registerCustomer("Mehmet", "Yılmaz");

        Account firstAccount = bank.openAccount(customer.getCustomerID(), AccountType.CHECKING);
        Account secondAccount = bank.openAccount(customer.getCustomerID(), AccountType.SAVINGS);

        firstAccount.deposit(new BigDecimal("500"), TEST_DATE);

        bank.transfer(firstAccount.getAccountNumber(), secondAccount.getAccountNumber(), new BigDecimal("200"), TEST_DATE);

        assertEquals(new BigDecimal("300"), firstAccount.getBalance());
        assertEquals(new BigDecimal("200"), secondAccount.getBalance());
    }

// Unsuccessful scenarios
    @Test
    void shouldRejectTransferToSameAccount() {
        assertThrows(InvalidTransactionException.class, () -> {
            bank.transfer("CA0000001", "CA0000001", new BigDecimal("100"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectNonExistingSourceAccount() {
        assertThrows(InvalidAccountException.class, () -> {
            bank.transfer("CA9999999", "SA0000001", new BigDecimal("100"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectNonExistingTargetAccount() {
        assertThrows(InvalidAccountException.class, () -> {
            bank.transfer("CA0000001", "SA9999999", new BigDecimal("100"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectTransferFromFrozenAccount() {
        checkingAccount.freezeAccount();

        assertThrows(FrozenAccountException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", new BigDecimal("100"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectTransferToFrozenAccount() {
        savingsAccount.freezeAccount();

        assertThrows(FrozenAccountException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", new BigDecimal("100"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectZeroTransferAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", BigDecimal.ZERO, TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectNegativeTransferAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", new BigDecimal("-100"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectNullTransferAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", null, TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectTransferWithNullDate() {
        assertThrows(InvalidTransactionException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", new BigDecimal("100"), null);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectTransferWithInsufficientFunds() {
        assertThrows(InsufficientFundsException.class, () -> {
            bank.transfer("CA0000001", "SA0000001", new BigDecimal("600"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }

    @Test
    void shouldRejectTransferBelowSavingsMinimumBalance() {
        assertThrows(InsufficientFundsException.class, () -> {
            bank.transfer("SA0000001", "CA0000001", new BigDecimal("150"), TEST_DATE);
        });

        assertAccountsUnchanged();
    }
}